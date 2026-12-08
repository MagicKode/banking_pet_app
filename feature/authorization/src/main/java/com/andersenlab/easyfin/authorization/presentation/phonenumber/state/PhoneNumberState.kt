package com.andersenlab.easyfin.authorization.presentation.phonenumber.state

import androidx.compose.runtime.Stable

@Stable
data class PhoneNumberState(
    val phoneNumber: String = "",

    val isPhoneNumberValid: Boolean = true,
    val isActiveButton: Boolean = false,
    val isShowPhoneNotification: Boolean = false,
    val isPostcodeValid: Boolean = true,
)
