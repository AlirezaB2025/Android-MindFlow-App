package com.mindflow.presentation.auth

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val success: Boolean = false,
) {
    val canSubmit: Boolean get() = isValidEmail(email) && isValidPassword(password) && !isLoading
}

