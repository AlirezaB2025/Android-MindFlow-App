package com.mindflow.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindflow.domain.repository.AuthRepository
import com.mindflow.domain.repository.PreferencesRepository
import com.mindflow.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val preferencesRepository: PreferencesRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _nextRoute = MutableStateFlow<String?>(null)
    val nextRoute: StateFlow<String?> = _nextRoute

    init {
        viewModelScope.launch {
            delay(650)
            val onboardingSeen = preferencesRepository.onboardingSeen.first()
            val hasUser = authRepository.currentUser.first() != null
            _nextRoute.value = when {
                !onboardingSeen -> Routes.Onboarding
                hasUser -> Routes.Main
                else -> Routes.Login
            }
        }
    }
}

