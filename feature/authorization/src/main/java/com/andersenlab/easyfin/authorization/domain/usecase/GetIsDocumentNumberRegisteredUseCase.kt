package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

class GetIsDocumentNumberRegisteredUseCase @Inject constructor(
    private val repository: AuthorizationRepository,
) {
    suspend operator fun invoke(documentNumber: String): Result<Unit, RootError> {
        return repository.getIsUserWithDocumentNumberRegistered(documentNumber)
    }
}
