package com.andersenlab.easyfin.otp.presentation

import com.andersenlab.easyfin.core.domain.model.FeatureType
import com.andersenlab.easyfin.core.domain.model.OtpPayload

data class OtpState(
    val firstName: String = "",
    val lastName: String = "",
    val pesel: String = "",
    val email: String = "",
    val otp: String = "",
    val otpPayload: OtpPayload = OtpPayload(),
    val isOtpValid: Boolean = false,
    val isOtpUpdated: Boolean = false,
    val isOtpValidated: Boolean = false,
    val isServerError: Boolean = false,
    val feature: FeatureType = FeatureType.SIGNUP
)
