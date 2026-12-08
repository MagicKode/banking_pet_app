package com.andersenlab.easyfin.authorization.presentation.state

import androidx.compose.runtime.Stable
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.core.domain.model.User

@Stable
data class SignUpState(
    val user: User = User(),
    val errorText: Int = R.string.empty_string,
    val lockTimer: Int = 0,
    val formattedLockTimer: String = "00:00",
    val logInAttempt: Int = 0,

    val isInputPeselValid: Boolean = true,
    val isInputPasswordValid: Boolean = true,
    val isInputFirstNameValid: Boolean = true,
    val isInputMiddleNameValid: Boolean = true,
    val isInputLastNameValid: Boolean = true,
    val isInputSelectedDateValid: Boolean = true,
    val isActiveButton: Boolean = false,
    val isLogInDataValid: Boolean = false,
    val isPrivacyAccepted: Boolean = false,

    val isShowLogInNotification: Boolean = false,
    val isSnowFirstLogInLockNotification: Boolean = false,
    val isSnowSecondLogInLockNotification: Boolean = false,
    val isLogInLock: Boolean = false,

    val isShowPeselValidationNotification: Boolean = false,
    val isShowPeselAlreadyRegistered: Boolean = false,
    val isAbleToContinue: Boolean = false,
    val isShowServerNotification: Boolean = false,
)
