package com.andersenlab.easyfin.authorization.data.model.dto

data class SendEmailOTPCredentialsRequest(
    val recipientEmail: String,
    val subject: String?,
    val content: String?,
    val pesel: String,
    val name: String,
    val surname: String,
)
