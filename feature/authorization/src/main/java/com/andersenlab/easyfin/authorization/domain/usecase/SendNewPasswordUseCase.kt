package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.model.Result
import javax.inject.Inject

class SendNewPasswordUseCase @Inject constructor(
    private val repository: AuthorizationRepository
) {
    suspend fun invoke(pesel: String, otp: String, newPassword: String): Result<Unit, RootError> {
        return repository.sendNewPassword(pesel, otp, newPassword)
    }
}
