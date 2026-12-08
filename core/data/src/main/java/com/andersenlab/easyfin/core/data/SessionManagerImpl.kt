package com.andersenlab.easyfin.core.data

import android.content.SharedPreferences
import com.andersenlab.easyfin.core.domain.SessionManager
import com.andersenlab.easyfin.core.domain.model.SessionState
import com.andersenlab.easyfin.core.domain.repository.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import timber.log.Timber
import javax.inject.Inject

class SessionManagerImpl @Inject constructor(
    private val sharedPreferences: SharedPreferences,
    private val userRepository: UserRepository
) : SessionManager {

    private val _sessionState = MutableStateFlow<SessionState>(SessionState.LoggedOut)
    override val sessionState: StateFlow<SessionState> = _sessionState

    init {
        checkSessionStatus()
    }

    override suspend fun startSession(accessToken: String) {
        saveLoginStatus(true)
        saveLoginTimestamp(System.currentTimeMillis())
        userRepository.saveAccessToken(accessToken)

        _sessionState.value = SessionState.LoggedIn
    }

    override suspend fun endSession() {
        saveLoginStatus(false)
        removeLoginTimestamp()
        userRepository.clearAccessToken()

        _sessionState.value = SessionState.LoggedOut
    }

    override suspend fun startSessionMonitor() {
        while (true) {
            delay(CHECK_INTERVAL)
            checkSessionStatus()
        }
    }

    override fun refreshSession() {
        if (sessionState.value is SessionState.LoggedIn) {
            saveLoginTimestamp(System.currentTimeMillis())
        }
    }

    private fun checkSessionStatus() {
        val isLoggedIn = getLoginStatus()
        val currentTime = System.currentTimeMillis()
        val loginTimestamp = getLoginTimestamp()

        val sessionValid = isLoggedIn && (currentTime - loginTimestamp <= SESSION_TIMEOUT)
        _sessionState.value = if (sessionValid) SessionState.LoggedIn else SessionState.LoggedOut
    }

    private fun saveLoginStatus(isLoggedIn: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_IS_LOGGED_IN, isLoggedIn).apply()
    }

    private fun getLoginStatus(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    private fun saveLoginTimestamp(timestamp: Long) {
        Timber.tag("SessionManager").d("Saving login timestamp: $timestamp")
        sharedPreferences.edit().putLong(KEY_LOGIN_TIMESTAMP, timestamp).apply()
        val savedTimestamp = sharedPreferences.getLong(KEY_LOGIN_TIMESTAMP, 0)
        Timber.tag("SessionManager").d("Timestamp saved in SharedPreferences: $savedTimestamp")
    }

    private fun getLoginTimestamp(): Long {
        val timestamp = sharedPreferences.getLong(KEY_LOGIN_TIMESTAMP, 0)
        Timber.tag("SessionManager").d("Login timestamp retrieved: $timestamp")
        return timestamp
    }

    private fun removeLoginTimestamp() {
        sharedPreferences.edit().remove(KEY_LOGIN_TIMESTAMP).apply()
    }

    companion object {
        private const val KEY_IS_LOGGED_IN = "KEY_IS_LOGGED_IN"
        private const val KEY_LOGIN_TIMESTAMP = "KEY_LOGIN_TIMESTAMP"

        private const val SESSION_TIMEOUT = 30 * 60 * 1000L
        private const val CHECK_INTERVAL = 30 * 1000L
    }
}
