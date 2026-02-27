package com.mindflow.presentation.journal

import com.mindflow.domain.model.JournalEntry

data class JournalUiState(
    val entries: List<JournalEntry> = emptyList(),
    val isCreateDialogOpen: Boolean = false,
    val pendingDelete: JournalEntry? = null,
    val errorMessage: String? = null,
)

