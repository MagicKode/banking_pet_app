package com.andersenlab.easyfin.core.domain.model

import java.io.Serializable

data class OtpPayload(
    val otp: String = "",
    val pesel: String = "",
) : Serializable
