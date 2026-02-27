package com.mindflow.domain.model

sealed interface AppResult<out T> {
    data class Success<T>(val value: T) : AppResult<T>
    data class Error(
        val message: String,
        val throwable: Throwable? = null,
    ) : AppResult<Nothing>
}

