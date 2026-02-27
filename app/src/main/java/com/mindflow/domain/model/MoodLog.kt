package com.mindflow.domain.model

data class MoodLog(
    val id: Long,
    val mood: MoodLevel,
    val note: String?,
    val timestamp: Long,
)

