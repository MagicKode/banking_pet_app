package com.andersenlab.easyfin.otp.domain.repository

import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.model.Result

interface OtpRepository {
    suspend fun requestOTP(pesel: String): Result<Unit, RootError>
    suspend fun checkIsOtpValid(pesel: String, otp: String): Result<Unit, RootError>
    suspend fun requestEmailOTP(
        recipientEmail: String,
        pesel: String,
        name: String,
        surname: String,
    ): Result<Unit, RootError>

    suspend fun checkIsEmailOtpValid(pesel: String, otp: String): Result<Unit, RootError>
}
