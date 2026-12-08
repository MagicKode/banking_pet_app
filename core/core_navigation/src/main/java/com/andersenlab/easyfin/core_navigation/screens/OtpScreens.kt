package com.andersenlab.easyfin.core_navigation.screens

import com.andersenlab.easyfin.core.domain.model.FeatureType
import kotlinx.serialization.Serializable

object OtpScreens {
    @Serializable
    data class Otp(
        val pesel: String = "",
        val featureType: FeatureType,
    )
}
