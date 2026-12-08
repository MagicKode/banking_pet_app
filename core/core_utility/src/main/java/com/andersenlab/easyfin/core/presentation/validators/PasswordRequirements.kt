package com.andersenlab.easyfin.core.presentation.validators

data class PasswordRequirements(
    val hasNumber: Boolean = false,
    val hasUppercase: Boolean = false,
    val hasLowercase: Boolean = false,
    val hasSpecialChar: Boolean = false,
    val hasOnlyLatin: Boolean = false,
    val isValidLength: Boolean = false,
    val isPasswordStrong: Boolean = false,
    val isPasswordWeak: Boolean = false,
)
