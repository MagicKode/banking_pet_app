package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.data.model.RegisterUserResponse
import com.andersenlab.easyfin.authorization.domain.model.UserData

internal fun RegisterUserResponse.toUserData(): UserData {
    return UserData(
        userId = userId.orEmpty(),
        firstName = firstName.orEmpty(),
        lastName = lastName.orEmpty()
    )
}
