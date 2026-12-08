package com.andersenlab.easyfin.core.data.repository

import com.andersenlab.easyfin.core.domain.PreferencesManager
import com.andersenlab.easyfin.core.domain.repository.LocalUserRepository
import javax.inject.Inject

internal class LocalUserRepositoryImpl @Inject constructor(
    private val preferencesManager: PreferencesManager
) : LocalUserRepository {

    override suspend fun setUserId(userId: String) {
        preferencesManager.write(USER_ID_KEY, userId)
    }

    override suspend fun getUserId(): String? {
        val stored = preferencesManager.read(USER_ID_KEY, defaultValue = "")
        return stored.ifBlank { null }
    }

    override suspend fun setUserSub(userSub: String) {
        preferencesManager.write(USER_SUB_KEY, userSub)
    }

    override suspend fun getUserSub(): String? {
        val stored = preferencesManager.read(USER_SUB_KEY, defaultValue = "")
        return stored.ifBlank { null }
    }

    override suspend fun setAccessToken(accessToken: String) {
        preferencesManager.write(ACCESS_TOKEN, accessToken)
    }

    override suspend fun getAccessToken(): String? {
        val stored = preferencesManager.read(ACCESS_TOKEN, defaultValue = "")
        return stored.ifBlank { null }
    }

    companion object {
        private const val USER_ID_KEY = "USER_ID_KEY"
        private const val USER_SUB_KEY = "USER_SUB_KEY"
        private const val ACCESS_TOKEN = "ACCESS_TOKEN"
    }
}
