package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.data.model.dto.UserResponse
import com.andersenlab.easyfin.authorization.domain.model.AuthResponse
import com.andersenlab.easyfin.core.domain.model.User

internal fun UserResponse.toAuthResponse(): AuthResponse {
    return AuthResponse(
        user = User(
            pesel = this.pesel,
        ),
        accessToken = this.accessToken
    )
}
