package com.example.core

import android.content.Context
import com.example.BuildConfig
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class CyberXRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth get() = Firebase.auth

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("Please sign in with Google to save to the cloud.")

    fun observeProfile(uid: String): Flow<UserProfile?> = flow {
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else null
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == uid) {
                        handleFirestoreError(firestoreError ?: error, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeQuestProgress(uid: String): Flow<List<QuestProgress>> = flow {
        val path = "users/$uid/questProgress"
        emitAll(
            db.collection("users").document(uid).collection("questProgress")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        QuestProgress::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == uid) {
                        handleFirestoreError(firestoreError ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeNotifications(uid: String): Flow<List<CyberNotification>> = flow {
        val path = "users/$uid/notifications"
        emitAll(
            db.collection("users").document(uid).collection("notifications")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CyberNotification::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == uid) {
                        handleFirestoreError(firestoreError ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureProfile(displayName: String, preferredLang: String): Result<Unit> {
        var path = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val safeName = displayName.trim().ifBlank { "Cyber Explorer" }.take(80)
            val safeLang = if (preferredLang == "hi") "hi" else "en"
            val docRef = db.collection("users").document(uid)
            path = docRef.path
            val existing = docRef.get().await()
            if (!existing.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "preferredLang" to safeLang,
                    "totalScore" to 0L,
                    "questsCompleted" to 0L,
                    "privacyScore" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
                seedInitialWelcomeNotification(uid)
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    private suspend fun seedInitialWelcomeNotification(uid: String) {
        val notifRef = db.collection("users").document(uid)
            .collection("notifications").document("welcome_cyberx")
        val payload = mapOf(
            "userId" to uid,
            "title" to "Welcome to CYBER X",
            "body" to "Your cloud safety vault is active. Complete Cyber Quest stages and use Smart Shield AI anytime.",
            "category" to "SYSTEM",
            "read" to false,
            "createdAt" to FieldValue.serverTimestamp()
        )
        runCatching { notifRef.set(payload).await() }
    }

    suspend fun updateLanguage(preferredLang: String): Result<Unit> {
        var path = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val safeLang = if (preferredLang == "hi") "hi" else "en"
            val docRef = db.collection("users").document(uid)
            path = docRef.path
            docRef.update(
                mapOf(
                    "preferredLang" to safeLang,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun updatePrivacyScore(privacyScore: Int): Result<Unit> {
        var path = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val clamped = privacyScore.coerceIn(0, 100).toLong()
            val docRef = db.collection("users").document(uid)
            path = docRef.path
            docRef.update(
                mapOf(
                    "privacyScore" to clamped,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun saveQuestStageResult(
        level: String,
        stage: Int,
        score: Int
    ): Result<Unit> {
        val safeLevel = when (level.uppercase()) {
            "MODERATE" -> "MODERATE"
            "ADVANCED" -> "ADVANCED"
            else -> "BASIC"
        }
        val safeStage = stage.coerceIn(1, 3)
        val safeScore = score.coerceIn(0, 3)
        val stageKey = "${safeLevel}_$safeStage"
        var path = "users/unauthenticated/questProgress/$stageKey"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
                .collection("questProgress").document(stageKey)
            path = docRef.path
            val snap = docRef.get().await()
            val prevBest = (snap.getLong("bestScore") ?: 0L).toInt()
            val prevAttempts = (snap.getLong("attempts") ?: 0L).toInt()
            if (!snap.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "level" to safeLevel,
                    "stage" to safeStage.toLong(),
                    "bestScore" to safeScore.toLong(),
                    "attempts" to 1L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            } else {
                val newBest = maxOf(prevBest, safeScore).toLong()
                val newAttempts = (prevAttempts + 1).coerceAtMost(1000).toLong()
                docRef.update(
                    mapOf(
                        "bestScore" to newBest,
                        "attempts" to newAttempts,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            // Refresh profile aggregates from saved stages
            val allStages = db.collection("users").document(uid)
                .collection("questProgress").get().await()
            val totalScore = allStages.documents.sumOf { (it.getLong("bestScore") ?: 0L) * 100L }
            val completedCount = allStages.documents.size.toLong()
            db.collection("users").document(uid).update(
                mapOf(
                    "totalScore" to totalScore.coerceAtMost(100000L),
                    "questsCompleted" to completedCount.coerceAtMost(1000L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun submitFeedback(rating: Int, message: String): Result<Unit> {
        var path = "users/unauthenticated/feedback"
        return try {
            val uid = requireUserId()
            val safeRating = rating.coerceIn(1, 5).toLong()
            val trimmed = message.trim().take(1000)
            val docRef = db.collection("users").document(uid)
                .collection("feedback").document()
            path = docRef.path
            val baseMap = mutableMapOf<String, Any>(
                "userId" to uid,
                "rating" to safeRating,
                "appVersion" to BuildConfig.VERSION_NAME.ifBlank { "1.0" }.take(20),
                "createdAt" to FieldValue.serverTimestamp()
            )
            if (trimmed.isNotEmpty()) {
                baseMap["message"] = trimmed
            }
            docRef.set(baseMap).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun markNotificationRead(notifId: String): Result<Unit> {
        var path = "users/unauthenticated/notifications/$notifId"
        return try {
            val uid = requireUserId()
            require(notifId.isNotBlank()) { "Notification ID cannot be blank." }
            val docRef = db.collection("users").document(uid)
                .collection("notifications").document(notifId)
            path = docRef.path
            docRef.update(mapOf("read" to true)).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }
}
