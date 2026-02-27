package com.mindflow.presentation.journal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.JournalEntry
import com.mindflow.domain.repository.JournalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class JournalViewModel @Inject constructor(
    private val journalRepository: JournalRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(JournalUiState())
    val state: StateFlow<JournalUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            journalRepository.observeEntries().collect { entries ->
                _state.value = _state.value.copy(entries = entries)
            }
        }
    }

    fun openCreate() {
        _state.value = _state.value.copy(isCreateDialogOpen = true, errorMessage = null)
    }

    fun closeCreate() {
        _state.value = _state.value.copy(isCreateDialogOpen = false, errorMessage = null)
    }

    fun requestDelete(entry: JournalEntry) {
        _state.value = _state.value.copy(pendingDelete = entry, errorMessage = null)
    }

    fun cancelDelete() {
        _state.value = _state.value.copy(pendingDelete = null, errorMessage = null)
    }

    fun createEntry(title: String, body: String, cbtNote: String) {
        viewModelScope.launch {
            when (val result = journalRepository.addEntry(title, body, cbtNote)) {
                is AppResult.Success -> _state.value = _state.value.copy(
                    isCreateDialogOpen = false,
                    errorMessage = null,
                )

                is AppResult.Error -> _state.value = _state.value.copy(errorMessage = result.message)
            }
        }
    }

    fun confirmDelete() {
        val entry = _state.value.pendingDelete ?: return
        viewModelScope.launch {
            when (val result = journalRepository.deleteEntry(entry)) {
                is AppResult.Success -> _state.value = _state.value.copy(pendingDelete = null)
                is AppResult.Error -> _state.value = _state.value.copy(errorMessage = result.message, pendingDelete = null)
            }
        }
    }
}

