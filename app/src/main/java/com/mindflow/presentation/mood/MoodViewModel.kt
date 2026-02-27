package com.mindflow.presentation.mood

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.MoodLevel
import com.mindflow.domain.repository.MoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MoodViewModel @Inject constructor(
    private val moodRepository: MoodRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(MoodUiState())
    val state: StateFlow<MoodUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            moodRepository.observeTodayMood().collect { log ->
                _state.value = _state.value.copy(todayLog = log)
            }
        }
    }

    fun selectMood(level: MoodLevel) {
        _state.value = _state.value.copy(selectedMood = level, errorMessage = null)
    }

    fun onNoteChange(value: String) {
        _state.value = _state.value.copy(note = value, errorMessage = null)
    }

    fun logMood() {
        val current = _state.value
        val selected = current.selectedMood ?: return
        if (!current.canSubmit) return

        _state.value = current.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            when (val result = moodRepository.logTodayMood(selected, current.note)) {
                is AppResult.Success -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        showConfirmation = true,
                        note = "",
                        selectedMood = null,
                    )
                    delay(1200)
                    _state.value = _state.value.copy(showConfirmation = false)
                }

                is AppResult.Error -> {
                    _state.value = _state.value.copy(isLoading = false, errorMessage = result.message)
                }
            }
        }
    }
}

