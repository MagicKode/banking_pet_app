package com.andersenlab.easyfin.authorization.data.model.dto

data class SetPasswordCredentialsRequest(
    val pesel: String,
    val password: String,
)
