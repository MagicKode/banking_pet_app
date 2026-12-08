package com.andersenlab.easyfin.authorization.domain.model

import com.andersenlab.easyfin.core.domain.model.User

data class AuthResponse(
    val user: User,
    val accessToken: String
)
