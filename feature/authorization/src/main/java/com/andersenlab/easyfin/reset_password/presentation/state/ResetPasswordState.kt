package com.andersenlab.easyfin.reset_password.presentation.state

import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.core.presentation.validators.PasswordRequirements

data class ResetPasswordState(
    val pesel: String = "",
    val newPassword: String = "",
    val confirmNewPassword: String = "",
    val passwordRequirements: PasswordRequirements = PasswordRequirements(),
    val otpState: String = "",
    val peselError: Int = R.string.empty_string,

    val isNewPasswordValid: Boolean = true,
    val isConfirmNewPassword: Boolean = true,
    val isPasswordReset: Boolean = false,
    val isPeselValid: Boolean = true,
    val isActiveButton: Boolean = false
)
