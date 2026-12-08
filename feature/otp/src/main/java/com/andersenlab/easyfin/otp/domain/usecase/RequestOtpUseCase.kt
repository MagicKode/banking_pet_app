package com.andersenlab.easyfin.otp.domain.usecase

import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.otp.domain.repository.OtpRepository
import javax.inject.Inject

class RequestOtpUseCase @Inject constructor(
    private val repository: OtpRepository
) {
    suspend fun invoke(
        pesel: String
    ): Result<Unit, RootError> {
        return repository.requestOTP(pesel)
    }
}
