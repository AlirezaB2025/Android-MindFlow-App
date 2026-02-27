package com.mindflow.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.AppUser
import com.mindflow.domain.repository.AuthRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class AuthRepositoryImpl(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
) : AuthRepository {

    override val currentUser: Flow<AppUser?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { fbAuth ->
            val user = fbAuth.currentUser
            trySend(
                user?.let {
                    AppUser(
                        uid = it.uid,
                        name = it.displayName?.takeIf { n -> n.isNotBlank() }
                            ?: it.email?.substringBefore("@").orEmpty(),
                        email = it.email.orEmpty(),
                    )
                },
            )
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun login(email: String, password: String): AppResult<Unit> {
        return runCatching {
            auth.signInWithEmailAndPassword(email.trim(), password).await()
            AppResult.Success(Unit)
        }.getOrElse { t ->
            AppResult.Error(message = t.message ?: "Login failed", throwable = t)
        }
    }

    override suspend fun register(name: String, email: String, password: String): AppResult<Unit> {
        return runCatching {
            val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()
            val user = result.user ?: error("User not created")

            user.updateProfile(
                UserProfileChangeRequest.Builder()
                    .setDisplayName(name.trim())
                    .build(),
            ).await()

            val data = mapOf(
                "name" to name.trim(),
                "email" to email.trim(),
                "streak" to 0,
                "created_at" to FieldValue.serverTimestamp(),
            )
            firestore.collection("users").document(user.uid).set(data).await()

            AppResult.Success(Unit)
        }.getOrElse { t ->
            AppResult.Error(message = t.message ?: "Registration failed", throwable = t)
        }
    }

    override suspend fun logout(): AppResult<Unit> {
        return runCatching {
            auth.signOut()
            AppResult.Success(Unit)
        }.getOrElse { t ->
            AppResult.Error(message = t.message ?: "Logout failed", throwable = t)
        }
    }
}

