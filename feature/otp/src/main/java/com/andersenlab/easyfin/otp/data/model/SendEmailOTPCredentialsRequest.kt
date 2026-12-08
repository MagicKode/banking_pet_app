package com.andersenlab.easyfin.otp.data.model

data class SendEmailOTPCredentialsRequest(
    val recipientEmail: String,
    val subject: String?,
    val content: String?,
    val pesel: String,
    val name: String,
    val surname: String,
)
