package com.andersenlab.easyfin.authorization.presentation.email.state

import androidx.compose.runtime.Stable

@Stable
data class EmailState(
    val email: String = "",
    val isEmailValid: Boolean = true,
    val isActiveButton: Boolean = false,
    val isShowServerNotification: Boolean = false,
    val isShowEmailNotification: Boolean = false,
    val isRegisteredUser: Boolean = false,
    val isShowSignUpNotification: Boolean = false,
)
