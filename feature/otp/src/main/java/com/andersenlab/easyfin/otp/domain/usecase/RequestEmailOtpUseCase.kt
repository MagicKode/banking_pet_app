package com.andersenlab.easyfin.otp.domain.usecase

import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.otp.domain.repository.OtpRepository
import javax.inject.Inject

class RequestEmailOtpUseCase @Inject constructor(
    private val repository: OtpRepository,
) {
    suspend fun invoke(recipientEmail: String, pesel: String, name: String, surname: String): Result<Unit, RootError> {
        return repository.requestEmailOTP(recipientEmail, pesel, name, surname)
    }
}
