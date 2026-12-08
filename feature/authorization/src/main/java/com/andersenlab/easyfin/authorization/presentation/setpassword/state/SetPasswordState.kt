package com.andersenlab.easyfin.authorization.presentation.setpassword.state

import androidx.compose.runtime.Stable
import com.andersenlab.easyfin.core.presentation.validators.PasswordRequirements

@Stable
data class SetPasswordState(
    val password: String = "",
    val confirmPassword: String = "",
    val isInputPasswordValid: Boolean = true,
    val isConfirmPassword: Boolean = true,
    val passwordRequirements: PasswordRequirements = PasswordRequirements(),
    val isActiveButton: Boolean = false,
    val isPasswordSet: Boolean = false,
    val isAbleToContinue: Boolean = false,
)
