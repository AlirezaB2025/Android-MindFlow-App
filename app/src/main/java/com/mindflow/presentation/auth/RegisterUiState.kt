package com.mindflow.presentation.auth

data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val success: Boolean = false,
) {
    val canSubmit: Boolean get() =
        isValidName(name) && isValidEmail(email) && isValidPassword(password) && !isLoading
}

