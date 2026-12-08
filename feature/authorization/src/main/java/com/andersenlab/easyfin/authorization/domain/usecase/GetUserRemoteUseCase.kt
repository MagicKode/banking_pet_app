package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.authorization.domain.model.AuthResponse
import com.andersenlab.easyfin.authorization.domain.model.UserCredentials
import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.repository.LocalUserRepository
import com.andersenlab.easyfin.core.extentions.writeToLocalDataStore
import javax.inject.Inject

class GetUserRemoteUseCase @Inject constructor(
    private val repository: AuthorizationRepository,
    private val userLocalUserRepository: LocalUserRepository
) {
    suspend fun invoke(pesel: String, password: String): Result<AuthResponse, RootError> {
        val authResult = repository.getUserRemote(pesel, password)
        return getAuthResult(authResult, pesel, password)
    }

    private suspend fun getAuthResult(
        authResult: Result<AuthResponse, RootError>,
        pesel: String,
        password: String
    ) = when (authResult) {

        is Result.Success -> {
            val userIdResult = repository.getUserIdByLoginData(pesel, password)
            writeToLocalDataStore(userLocalUserRepository::setAccessToken, authResult.data.accessToken)
            fetchUserId(userIdResult, authResult)
        }

        is Result.Error -> authResult
    }

    private suspend fun fetchUserId(
        userIdResult: Result<UserCredentials, RootError>,
        authResult: Result<AuthResponse, RootError>
    ) = when (userIdResult) {

        is Result.Success -> {
            writeToLocalDataStore(userLocalUserRepository::setUserId, userIdResult.data.userId)
            writeToLocalDataStore(userLocalUserRepository::setUserSub, userIdResult.data.userSub)
            authResult
        }

        is Result.Error -> {
            Result.Error(userIdResult.error)
        }
    }
}
