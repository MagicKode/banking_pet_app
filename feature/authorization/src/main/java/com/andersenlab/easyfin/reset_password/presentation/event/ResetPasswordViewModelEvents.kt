package com.andersenlab.easyfin.reset_password.presentation.event

interface ResetPasswordViewModelEvents {
    fun onPeselUpdated(pesel: String)
    fun onNewPasswordUpdated(newPassword: String)
    fun onConfirmNewPasswordUpdated(newPassword: String)
    fun onPasswordReset()
    fun onOtpStateUpdate(otp: String)
    fun requestOtp()
    fun sendNewPassword()
}
