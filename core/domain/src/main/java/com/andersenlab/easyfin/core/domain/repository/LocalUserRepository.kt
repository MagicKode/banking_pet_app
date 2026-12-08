package com.andersenlab.easyfin.core.domain.repository

interface LocalUserRepository {

    suspend fun setUserId(userId: String)
    suspend fun getUserId(): String? = null

    suspend fun setUserSub(userSub: String)
    suspend fun getUserSub(): String? = null

    suspend fun setAccessToken(accessToken: String)
    suspend fun getAccessToken(): String? = null
}
