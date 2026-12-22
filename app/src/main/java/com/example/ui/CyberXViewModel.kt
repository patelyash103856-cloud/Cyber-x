package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.AppLanguage
import com.example.core.CyberNotification
import com.example.core.CyberXAiService
import com.example.core.CyberXRepository
import com.example.core.HarmonyReviewResult
import com.example.core.LoadState
import com.example.core.QuestProgress
import com.example.core.SmartShieldReport
import com.example.core.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

data class CompanionChatMessage(
    val isUser: Boolean,
    val text: String,
    val isStreaming: Boolean = false
)

class CyberXViewModel(
    private val repository: CyberXRepository,
    private val aiService: CyberXAiService = CyberXAiService()
) : ViewModel() {

    private val auth = Firebase.auth

    private val _currentUser = MutableStateFlow<FirebaseUser?>(auth.currentUser)
    val currentUser: StateFlow<FirebaseUser?> = _currentUser.asStateFlow()

    private val _language = MutableStateFlow(AppLanguage.ENGLISH)
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    private val _profile = MutableStateFlow<UserProfile?>(null)
    val profile: StateFlow<UserProfile?> = _profile.asStateFlow()

    private val _questProgress = MutableStateFlow<List<QuestProgress>>(emptyList())
    val questProgress: StateFlow<List<QuestProgress>> = _questProgress.asStateFlow()

    private val _notifications = MutableStateFlow<List<CyberNotification>>(emptyList())
    val notifications: StateFlow<List<CyberNotification>> = _notifications.asStateFlow()

    private val _cloudMessage = MutableStateFlow<String?>(null)
    val cloudMessage: StateFlow<String?> = _cloudMessage.asStateFlow()

    // Smart Shield AI state
    private val _shieldState = MutableStateFlow<LoadState<SmartShieldReport>>(LoadState.Idle)
    val shieldState: StateFlow<LoadState<SmartShieldReport>> = _shieldState.asStateFlow()

    // Cyber Companion Chat state
    private val _chatMessages = MutableStateFlow(
        listOf(
            CompanionChatMessage(
                isUser = false,
                text = "Hello! I am Cyber Companion. Ask me anything about cyberbullying, phishing, online fraud, strong passwords, privacy settings, or your digital rights."
            )
        )
    )
    val chatMessages: StateFlow<List<CompanionChatMessage>> = _chatMessages.asStateFlow()

    private val _chatBusy = MutableStateFlow(false)
    val chatBusy: StateFlow<Boolean> = _chatBusy.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()

    // Cyber Harmony AI comment review state
    private val _harmonyState = MutableStateFlow<LoadState<HarmonyReviewResult>>(LoadState.Idle)
    val harmonyState: StateFlow<LoadState<HarmonyReviewResult>> = _harmonyState.asStateFlow()

    // Feedback state
    private val _feedbackState = MutableStateFlow<LoadState<String>>(LoadState.Idle)
    val feedbackState: StateFlow<LoadState<String>> = _feedbackState.asStateFlow()

    // Local privacy checklist toggles (synced to Firestore when signed in)
    private val _privacyChecks = MutableStateFlow<Set<String>>(emptySet())
    val privacyChecks: StateFlow<Set<String>> = _privacyChecks.asStateFlow()

    private var profileJob: Job? = null
    private var questJob: Job? = null
    private var notifJob: Job? = null

    private val authListener = FirebaseAuth.AuthStateListener { firebaseAuth ->
        val user = firebaseAuth.currentUser
        _currentUser.value = user
        if (user != null) {
            attachUserListeners(user)
        } else {
            detachUserListeners()
            _profile.value = null
            _questProgress.value = emptyList()
            _notifications.value = emptyList()
        }
    }

    init {
        auth.addAuthStateListener(authListener)
        auth.currentUser?.let { attachUserListeners(it) }
    }

    private fun attachUserListeners(user: FirebaseUser) {
        detachUserListeners()
        val uid = user.uid
        viewModelScope.launch {
            repository.ensureProfile(
                displayName = user.displayName ?: "Cyber Explorer",
                preferredLang = _language.value.code
            )
        }
        profileJob = viewModelScope.launch {
            repository.observeProfile(uid)
                .catch { error ->
                    val fe = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fe == null && error is CancellationException) throw error
                    Log.w(TAG, "Profile listener error", fe ?: error)
                }
                .collect { prof ->
                    _profile.value = prof
                    if (prof != null && prof.preferredLang == "hi") {
                        _language.value = AppLanguage.HINDI
                    }
                }
        }
        questJob = viewModelScope.launch {
            repository.observeQuestProgress(uid)
                .catch { error ->
                    val fe = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fe == null && error is CancellationException) throw error
                    Log.w(TAG, "Quest progress listener error", fe ?: error)
                }
                .collect { list -> _questProgress.value = list }
        }
        notifJob = viewModelScope.launch {
            repository.observeNotifications(uid)
                .catch { error ->
                    val fe = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fe == null && error is CancellationException) throw error
                    Log.w(TAG, "Notifications listener error", fe ?: error)
                }
                .collect { list -> _notifications.value = list }
        }
    }

    private fun detachUserListeners() {
        profileJob?.cancel(); profileJob = null
        questJob?.cancel(); questJob = null
        notifJob?.cancel(); notifJob = null
    }

    fun setLanguage(lang: AppLanguage) {
        _language.value = lang
        if (_currentUser.value != null) {
            viewModelScope.launch {
                repository.updateLanguage(lang.code)
            }
        }
    }

    fun clearCloudMessage() {
        _cloudMessage.value = null
    }

    fun togglePrivacyCheck(key: String, totalCount: Int) {
        val updated = _privacyChecks.value.toMutableSet()
        if (!updated.add(key)) updated.remove(key)
        _privacyChecks.value = updated
        if (_currentUser.value != null && totalCount > 0) {
            val pct = (updated.size * 100) / totalCount
            viewModelScope.launch {
                repository.updatePrivacyScore(pct)
            }
        }
    }

    fun recordQuestStage(levelKey: String, stage: Int, score: Int) {
        if (_currentUser.value == null) return
        viewModelScope.launch {
            repository.saveQuestStageResult(levelKey, stage, score)
                .onSuccess { _cloudMessage.value = "Stage progress synced to your CYBER X cloud vault." }
                .onFailure { _cloudMessage.value = it.localizedMessage ?: "Could not sync progress." }
        }
    }

    fun markNotificationRead(notifId: String) {
        if (_currentUser.value == null) return
        viewModelScope.launch {
            repository.markNotificationRead(notifId)
        }
    }

    fun analyzeWithSmartShield(concern: String) {
        val trimmed = concern.trim()
        if (trimmed.length < 5) {
            _shieldState.value = LoadState.Error("Please describe your cyber concern in a few words.")
            return
        }
        viewModelScope.launch {
            _shieldState.value = LoadState.Loading
            try {
                val report = aiService.analyzeThreat(trimmed, _language.value.code)
                _shieldState.value = LoadState.Success(report)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Smart Shield AI timed out", e)
                _shieldState.value = LoadState.Error("Smart Shield AI timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Smart Shield AI error", e)
                _shieldState.value = LoadState.Error(e.localizedMessage ?: "AI analysis failed. Check connection and try again.")
            }
        }
    }

    fun resetSmartShield() {
        _shieldState.value = LoadState.Idle
    }

    fun sendCompanionMessage(prompt: String) {
        val trimmed = prompt.trim()
        if (trimmed.isEmpty() || _chatBusy.value) return
        val historySnapshot = _chatMessages.value.map { it.isUser to it.text }
        _chatError.value = null
        _chatBusy.value = true
        _chatMessages.value = _chatMessages.value +
            CompanionChatMessage(isUser = true, text = trimmed) +
            CompanionChatMessage(isUser = false, text = "", isStreaming = true)

        viewModelScope.launch {
            try {
                val reply = aiService.sendCompanionMessageStream(
                    history = historySnapshot,
                    userMessage = trimmed,
                    languageCode = _language.value.code
                ) { partial ->
                    val current = _chatMessages.value.toMutableList()
                    if (current.isNotEmpty() && !current.last().isUser) {
                        current[current.lastIndex] = CompanionChatMessage(false, partial, isStreaming = true)
                        _chatMessages.value = current
                    }
                }
                val current = _chatMessages.value.toMutableList()
                if (current.isNotEmpty() && !current.last().isUser) {
                    if (reply.isBlank()) {
                        current.removeAt(current.lastIndex)
                        _chatError.value = "Cyber Companion returned an empty reply."
                    } else {
                        current[current.lastIndex] = CompanionChatMessage(false, reply, isStreaming = false)
                    }
                    _chatMessages.value = current
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Companion chat timed out", e)
                removePendingStreamBubble()
                _chatError.value = "Response timed out. Please try again."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Companion chat error", e)
                removePendingStreamBubble()
                _chatError.value = e.localizedMessage ?: "Could not reach Cyber Companion right now."
            } finally {
                _chatBusy.value = false
            }
        }
    }

    private fun removePendingStreamBubble() {
        val list = _chatMessages.value
        if (list.isNotEmpty() && list.last().isStreaming) {
            _chatMessages.value = list.dropLast(1)
        }
    }

    fun reviewCommentWithHarmonyAi(comment: String) {
        val trimmed = comment.trim()
        if (trimmed.isEmpty()) {
            _harmonyState.value = LoadState.Error("Write a sample comment to review.")
            return
        }
        viewModelScope.launch {
            _harmonyState.value = LoadState.Loading
            try {
                val res = aiService.reviewCommentRespectfulness(trimmed, _language.value.code)
                _harmonyState.value = LoadState.Success(res)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Harmony AI timed out", e)
                _harmonyState.value = LoadState.Error("Review timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Harmony AI failed", e)
                _harmonyState.value = LoadState.Error(e.localizedMessage ?: "Unable to review comment.")
            }
        }
    }

    fun submitFeedback(rating: Int, message: String) {
        if (_currentUser.value == null) {
            _feedbackState.value = LoadState.Error("Please sign in with Google to save feedback permanently.")
            return
        }
        viewModelScope.launch {
            _feedbackState.value = LoadState.Loading
            repository.submitFeedback(rating, message)
                .onSuccess {
                    _feedbackState.value = LoadState.Success("Thank you! Your feedback has been saved securely.")
                }
                .onFailure {
                    _feedbackState.value = LoadState.Error(it.localizedMessage ?: "Failed to submit feedback.")
                }
        }
    }

    fun resetFeedbackState() {
        _feedbackState.value = LoadState.Idle
    }

    override fun onCleared() {
        super.onCleared()
        auth.removeAuthStateListener(authListener)
        detachUserListeners()
    }

    private companion object {
        const val TAG = "CyberXViewModel"
    }
}
