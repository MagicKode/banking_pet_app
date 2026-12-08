package com.andersenlab.easyfin.authorization.domain.usecase.impl

import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.authorization.domain.usecase.GetCountryUseCase
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import javax.inject.Inject

class GetCountryUseCaseImpl @Inject constructor(
    private val authorizationRepository: AuthorizationRepository
) : GetCountryUseCase {
    override suspend fun invoke(): Result<List<Country>, RootError> {
        return authorizationRepository.getCountries()
    }
}
