package com.andersenlab.easyfin.otp.presentation.events

import com.andersenlab.easyfin.core.domain.model.FeatureType

interface OTPViewModelEvents {
    fun onUpdateOtp(otp: String)
    fun onRequestOtp()
    fun onValidateOtp()
    fun onUpdateIsOtpUpdated(value: Boolean)
    fun onUpdateIsOtpValidated(value: Boolean)
    fun onUpdateState(feature: FeatureType, pesel: String)
}
