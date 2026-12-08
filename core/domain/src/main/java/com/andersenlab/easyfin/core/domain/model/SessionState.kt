package com.andersenlab.easyfin.core.domain.model

sealed class SessionState {
    object LoggedIn : SessionState()
    object LoggedOut : SessionState()
}
