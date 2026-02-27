package com.mindflow.domain.model

data class JournalEntry(
    val id: Long,
    val title: String,
    val body: String,
    val cbtNote: String,
    val timestamp: Long,
)

