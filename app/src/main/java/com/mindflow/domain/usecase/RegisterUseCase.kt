package com.mindflow.domain.usecase

import com.mindflow.domain.repository.AuthRepository

class RegisterUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(name: String, email: String, password: String) =
        authRepository.register(name, email, password)
}

