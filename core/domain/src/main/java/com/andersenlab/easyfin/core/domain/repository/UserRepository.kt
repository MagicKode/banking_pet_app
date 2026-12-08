package com.andersenlab.easyfin.core.domain.repository

import kotlinx.coroutines.flow.Flow

interface UserRepository {

    suspend fun saveAccessToken(accessToken: String)
    suspend fun getAccessToken(): Flow<String>
    suspend fun clearAccessToken()
}
