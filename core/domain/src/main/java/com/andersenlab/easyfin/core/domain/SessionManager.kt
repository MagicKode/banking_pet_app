package com.andersenlab.easyfin.core.domain

import com.andersenlab.easyfin.core.domain.model.SessionState
import kotlinx.coroutines.flow.StateFlow

interface SessionManager {
    val sessionState: StateFlow<SessionState>
    suspend fun startSession(accessToken: String)
    suspend fun endSession()
    suspend fun startSessionMonitor()
    fun refreshSession()
}
