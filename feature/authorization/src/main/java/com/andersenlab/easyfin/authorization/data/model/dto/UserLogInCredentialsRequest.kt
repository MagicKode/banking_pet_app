package com.andersenlab.easyfin.authorization.data.model.dto

data class UserLogInCredentialsRequest(
    val pesel: String,
    val password: String
)
