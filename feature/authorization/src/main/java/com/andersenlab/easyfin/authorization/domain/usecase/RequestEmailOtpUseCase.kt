package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

class RequestEmailOtpUseCase @Inject constructor(
    private val repository: AuthorizationRepository,
) {
    suspend operator fun invoke(
        email: String,
        pesel: String,
        name: String,
        surname: String,
    ): Result<Unit, RootError> {
        return repository.requestEmailOTP(
            email = email,
            pesel = pesel,
            name = name,
            surname = surname
        )
    }
}
