package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.data.model.UserIdResponse
import com.andersenlab.easyfin.authorization.domain.model.UserCredentials

internal fun UserIdResponse.toUserCredentials(): UserCredentials {
    return UserCredentials(
        userId = userId.orEmpty(),
        userSub = userSub.orEmpty(),
        email = email.orEmpty()
    )
}
