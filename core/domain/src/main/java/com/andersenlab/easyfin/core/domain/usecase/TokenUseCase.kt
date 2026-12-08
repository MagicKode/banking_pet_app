package com.andersenlab.easyfin.core.domain.usecase

import com.andersenlab.easyfin.core.domain.SessionManager
import com.andersenlab.easyfin.core.domain.repository.LocalUserRepository
import javax.inject.Inject

class TokenUseCase @Inject constructor(
    private val localUserRepository: LocalUserRepository,
    private val sessionManager: SessionManager,
) {

    suspend fun invoke(): String? {
        val token = localUserRepository.getAccessToken()
        if (token.isNullOrBlank()) {
            sessionManager.endSession()
            return null
        }
        return token
    }
}
