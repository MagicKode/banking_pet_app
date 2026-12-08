package com.andersenlab.easyfin.authorization.data.model.dto

data class ResetPasswordCredentialsRequest(
    val pesel: String,
    val otp: String,
    val newPassword: String
)
