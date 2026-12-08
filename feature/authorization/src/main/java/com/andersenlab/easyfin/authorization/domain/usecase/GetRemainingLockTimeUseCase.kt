package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.authorization.domain.model.RemainingLockTime
import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

class GetRemainingLockTimeUseCase @Inject constructor(
    private val repository: AuthorizationRepository,
) {
    suspend fun invoke(
        pesel: String
    ): Result<RemainingLockTime, RootError> {
        return repository.getRemainingLockTime(pesel)
    }
}
