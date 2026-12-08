package com.andersenlab.easyfin.otp.data.repository

import com.andersenlab.easyfin.core.data.utils.apiExecute
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.otp.data.api.OtpService
import com.andersenlab.easyfin.otp.data.model.SendEmailOTPCredentialsRequest
import com.andersenlab.easyfin.otp.domain.repository.OtpRepository
import javax.inject.Inject

class OtpRepositoryImpl @Inject constructor(
    private val apiService: OtpService,
) : OtpRepository {

    override suspend fun requestOTP(pesel: String): Result<Unit, RootError> =
        apiExecute { apiService.postSendOtp(pesel) }

    override suspend fun checkIsOtpValid(pesel: String, otp: String): Result<Unit, RootError> =
        apiExecute { apiService.getIsOtpValid(pesel, otp) }

    override suspend fun requestEmailOTP(
        recipientEmail: String,
        pesel: String,
        name: String,
        surname: String,
    ): Result<Unit, RootError> =
        apiExecute {
            apiService.postSendEmailOtp(
                SendEmailOTPCredentialsRequest(
                    recipientEmail = recipientEmail,
                    subject = null,
                    content = null,
                    pesel = pesel,
                    name = name,
                    surname = surname
                )
            )
        }

    override suspend fun checkIsEmailOtpValid(pesel: String, otp: String): Result<Unit, RootError> =
        apiExecute { apiService.getIsEmailOtpValid(otp, pesel) }
}
