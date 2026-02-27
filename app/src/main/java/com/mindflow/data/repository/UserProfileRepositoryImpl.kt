package com.mindflow.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.UserProfile
import com.mindflow.domain.repository.AuthRepository
import com.mindflow.domain.repository.UserProfileRepository
import javax.inject.Inject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.tasks.await

class UserProfileRepositoryImpl @Inject constructor(
    private val authRepository: AuthRepository,
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
) : UserProfileRepository {

    override val currentProfile: Flow<UserProfile?> =
        authRepository.currentUser.flatMapLatest { user ->
            if (user == null) return@flatMapLatest flowOf(null)

            callbackFlow {
                val reg = firestore.collection("users").document(user.uid)
                    .addSnapshotListener { snapshot, error ->
                        if (error != null) {
                            trySend(null)
                            return@addSnapshotListener
                        }
                        val data = snapshot?.data
                        val name = (data?.get("name") as? String).orEmpty().ifBlank { user.name }
                        val email = (data?.get("email") as? String).orEmpty().ifBlank { user.email }
                        val streak = (data?.get("streak") as? Long)?.toInt() ?: 0
                        trySend(UserProfile(uid = user.uid, name = name, email = email, streak = streak))
                    }
                awaitClose { reg.remove() }
            }
        }

    override suspend fun updateDisplayName(name: String): AppResult<Unit> {
        val currentUser = auth.currentUser ?: return AppResult.Error("Not authenticated")
        return runCatching {
            currentUser.updateProfile(
                UserProfileChangeRequest.Builder()
                    .setDisplayName(name.trim())
                    .build(),
            ).await()
            firestore.collection("users").document(currentUser.uid)
                .update(mapOf("name" to name.trim()))
                .await()
            AppResult.Success(Unit)
        }.getOrElse { t ->
            AppResult.Error(message = t.message ?: "Update failed", throwable = t)
        }
    }
}

