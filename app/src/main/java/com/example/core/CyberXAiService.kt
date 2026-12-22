package com.example.core

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "CyberXAiService"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

data class SmartShieldReport(
    val riskLevel: String,
    val riskExplanation: String,
    val safetyGuidance: String,
    val actionSteps: List<String>,
    val officialResources: List<String>
)

data class HarmonyReviewResult(
    val tone: String,
    val isRespectful: Boolean,
    val explanation: String,
    val kinderRewrite: String
)

class CyberXAiService {

    private val smartShieldSchema = Schema.obj(
        properties = mapOf(
            "riskLevel" to Schema.enumeration(
                values = listOf("LOW", "MODERATE", "HIGH", "CRITICAL"),
                description = "Severity level of the cyber safety concern."
            ),
            "riskExplanation" to Schema.string(
                description = "Clear, age-appropriate explanation of what threat or risk is involved."
            ),
            "safetyGuidance" to Schema.string(
                description = "Personalized calm guidance tailored to the user's concern."
            ),
            "actionSteps" to Schema.array(
                items = Schema.string(),
                description = "3 to 5 concrete step-by-step actions the user should take right now."
            ),
            "officialResources" to Schema.array(
                items = Schema.string(),
                description = "Verified Indian and official cyber reporting channels (e.g. cybercrime.gov.in, Helpline 1930, CERT-In, RBI/NPCI)."
            )
        )
    )

    private val harmonySchema = Schema.obj(
        properties = mapOf(
            "tone" to Schema.enumeration(
                values = listOf("KIND", "NEUTRAL", "HURTFUL", "HOSTILE"),
                description = "Overall emotional tone of the draft comment."
            ),
            "isRespectful" to Schema.boolean(
                description = "True if the comment is respectful and safe to post."
            ),
            "explanation" to Schema.string(
                description = "Short supportive explanation of how this comment could make someone feel."
            ),
            "kinderRewrite" to Schema.string(
                description = "A respectful, empathetic way to express the same idea."
            )
        )
    )

    private val smartShieldSystemInstruction = content {
        text(
            "You are Smart Shield AI inside CYBER X, a calm, reassuring cybercrime awareness assistant. " +
                "Never ask users for real passwords, OTPs, bank account numbers, or Aadhaar details. " +
                "Explain digital threats clearly so both children and adults understand. " +
                "Recommend official verified resources when relevant: National Cybercrime Reporting Portal (https://cybercrime.gov.in/), " +
                "National Financial Cyber Fraud Helpline 1930, CERT-In (https://www.cert-in.org.in/), RBI (https://www.rbi.org.in/), NPCI (https://www.npci.org.in/). " +
                "Respond strictly in the requested language (English or Hindi)."
        )
    }

    private val companionSystemInstruction = content {
        text(
            "You are Cyber Companion inside CYBER X, a friendly, trustworthy conversational cyber safety mentor " +
                "helping children, teenagers, and adults learn about cyberbullying, phishing, online fraud, " +
                "password safety, social media privacy, digital rights, and online security. " +
                "Keep answers structured, concise (3-6 sentences or crisp bullets), empathetic, and easy to understand. " +
                "Never collect personal data, real passwords, or OTPs. Reply in the language requested by the user."
        )
    }

    private fun buildJsonModel(
        modelName: String,
        level: ThinkingLevel,
        schema: Schema,
        sysInstruction: Content
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        systemInstruction = sysInstruction,
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = 4096
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }
    )

    private fun buildChatModel(
        modelName: String,
        level: ThinkingLevel
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        systemInstruction = companionSystemInstruction,
        generationConfig = generationConfig {
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }
    )

    private val primaryShieldModel by lazy {
        buildJsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, smartShieldSchema, smartShieldSystemInstruction)
    }
    private val fallbackShieldModel by lazy {
        buildJsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, smartShieldSchema, smartShieldSystemInstruction)
    }

    private val primaryHarmonyModel by lazy {
        buildJsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, harmonySchema, companionSystemInstruction)
    }
    private val fallbackHarmonyModel by lazy {
        buildJsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, harmonySchema, companionSystemInstruction)
    }

    private val primaryChatModel by lazy { buildChatModel(PRIMARY_MODEL, ThinkingLevel.LOW) }
    private val fallbackChatModel by lazy { buildChatModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL) }

    private fun isTransientFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(msg) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; failing over to $FALLBACK_MODEL", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientFailure(e)) throw e
            Log.w(TAG, "Primary model transient error; failing over to $FALLBACK_MODEL", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun analyzeThreat(
        concern: String,
        languageCode: String
    ): SmartShieldReport {
        val langLabel = if (languageCode == "hi") "Hindi (Devanagari script)" else "English"
        val prompt = "User cyber safety concern: \"${concern.trim()}\"\n" +
            "Respond entirely in $langLabel."

        val jsonText = runWithFallback(primaryShieldModel, fallbackShieldModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (jsonText.isBlank()) {
            throw IllegalStateException("Smart Shield AI returned an empty response.")
        }
        val obj = JSONObject(jsonText)
        val stepsArr = obj.getJSONArray("actionSteps")
        val resArr = obj.getJSONArray("officialResources")
        return SmartShieldReport(
            riskLevel = obj.optString("riskLevel", "MODERATE"),
            riskExplanation = obj.getString("riskExplanation"),
            safetyGuidance = obj.getString("safetyGuidance"),
            actionSteps = (0 until stepsArr.length()).map { stepsArr.getString(it) },
            officialResources = (0 until resArr.length()).map { resArr.getString(it) }
        )
    }

    suspend fun sendCompanionMessageStream(
        history: List<Pair<Boolean, String>>,
        userMessage: String,
        languageCode: String,
        onPartialText: (String) -> Unit
    ): String {
        val langLabel = if (languageCode == "hi") "Hindi" else "English"
        val sdkHistory = history.takeLast(12).map { (isUser, text) ->
            content(if (isUser) "user" else "model") { text(text) }
        }
        val prompt = "$userMessage\n(Please respond in $langLabel.)"
        return runWithFallback(primaryChatModel, fallbackChatModel) { model ->
            val chat = model.startChat(history = sdkHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onPartialText(buffer.toString())
                }
            }
            buffer.toString()
        }
    }

    suspend fun reviewCommentRespectfulness(
        draftComment: String,
        languageCode: String
    ): HarmonyReviewResult {
        val langLabel = if (languageCode == "hi") "Hindi" else "English"
        val prompt = "Review this draft social media comment for empathy, kindness, and cyberbullying risk:\n" +
            "\"${draftComment.trim()}\"\nRespond in $langLabel."

        val jsonText = runWithFallback(primaryHarmonyModel, fallbackHarmonyModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (jsonText.isBlank()) {
            throw IllegalStateException("Comment reviewer returned an empty response.")
        }
        val obj = JSONObject(jsonText)
        return HarmonyReviewResult(
            tone = obj.optString("tone", "NEUTRAL"),
            isRespectful = obj.optBoolean("isRespectful", true),
            explanation = obj.getString("explanation"),
            kinderRewrite = obj.getString("kinderRewrite")
        )
    }
}
