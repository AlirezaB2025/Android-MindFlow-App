package com.mindflow.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindflow.domain.repository.MoodRepository
import com.mindflow.domain.repository.UserProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userProfileRepository: UserProfileRepository,
    private val moodRepository: MoodRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(
        HomeUiState(
            dateLabel = formatToday(),
            dailyAffirmation = affirmationOfTheDay(),
        ),
    )
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            userProfileRepository.currentProfile.collect { profile ->
                _state.value = _state.value.copy(
                    name = profile?.name.orEmpty(),
                    streakCount = profile?.streak ?: 0,
                )
            }
        }

        viewModelScope.launch {
            moodRepository.observeTodayMood().collect { log ->
                _state.value = _state.value.copy(
                    todayMoodLabel = log?.mood?.label,
                    todayMoodNote = log?.note,
                )
            }
        }
    }
}

private fun formatToday(): String {
    val formatter = DateTimeFormatter.ofPattern("EEEE, MMM d")
    return LocalDate.now().format(formatter)
}

private fun affirmationOfTheDay(): String {
    val affirmations = listOf(
        "I can take this moment one breath at a time.",
        "My feelings are valid, and they will pass.",
        "Small steps still move me forward.",
        "I deserve kindness—especially from myself.",
        "I am learning to trust my ability to cope.",
        "It’s okay to pause and reset.",
        "I can ask for help when I need it.",
        "I am more than my hardest day.",
        "I choose progress, not perfection.",
        "I can create calm in small ways today.",
    )
    val index = (LocalDate.now().toEpochDay() % affirmations.size).toInt()
    return affirmations[index]
}

