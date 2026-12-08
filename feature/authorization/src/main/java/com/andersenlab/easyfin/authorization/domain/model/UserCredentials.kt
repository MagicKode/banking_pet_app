package com.andersenlab.easyfin.authorization.domain.model

data class UserCredentials(
    val userId: String,
    val userSub: String,
    val email: String
)
