package com.andersenlab.easyfin.authorization.domain.usecase

import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError

fun interface GetCountryUseCase {
    suspend operator fun invoke(): Result<List<Country>, RootError>
}
