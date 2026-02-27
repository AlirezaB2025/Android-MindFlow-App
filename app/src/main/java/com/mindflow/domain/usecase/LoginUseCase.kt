package com.mindflow.domain.usecase

import com.mindflow.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(email: String, password: String) =
        authRepository.login(email, password)
}

