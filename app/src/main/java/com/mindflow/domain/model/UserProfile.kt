package com.mindflow.domain.model

data class UserProfile(
    val uid: String,
    val name: String,
    val email: String,
    val streak: Int,
)

