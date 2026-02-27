package com.mindflow.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindflow.domain.model.AppResult
import com.mindflow.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterUiState())
    val state: StateFlow<RegisterUiState> = _state.asStateFlow()

    fun onNameChange(value: String) {
        _state.value = _state.value.copy(name = value, errorMessage = null)
    }

    fun onEmailChange(value: String) {
        _state.value = _state.value.copy(email = value, errorMessage = null)
    }

    fun onPasswordChange(value: String) {
        _state.value = _state.value.copy(password = value, errorMessage = null)
    }

    fun register() {
        val current = _state.value
        if (!current.canSubmit) return

        _state.value = current.copy(isLoading = true, errorMessage = null)
        viewModelScope.launch {
            when (val result = registerUseCase(current.name, current.email, current.password)) {
                is AppResult.Success -> _state.value =
                    _state.value.copy(isLoading = false, success = true)

                is AppResult.Error -> _state.value =
                    _state.value.copy(isLoading = false, errorMessage = result.message)
            }
        }
    }
}

