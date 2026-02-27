package com.mindflow.presentation.auth

internal fun isValidEmail(email: String): Boolean =
    email.trim().contains("@") && email.trim().contains(".")

internal fun isValidPassword(password: String): Boolean =
    password.length >= 6

internal fun isValidName(name: String): Boolean =
    name.trim().length >= 2

