package com.andersenlab.easyfin.profile.api.domain.usecase

import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.profile.api.domain.repository.PersonalDataRepository
import com.andersenlab.easyfin.profile.api.domain.result.PersonalDataResult
import javax.inject.Inject

class GetPersonalDataUseCase @Inject constructor(
    private val repository: PersonalDataRepository
) {
    suspend operator fun invoke(pesel: String): PersonalDataResult {
        return when (val result = repository.getPersonalData(pesel)) {
            is Result.Success -> PersonalDataResult.Success(result.data)
            is Result.Error -> PersonalDataResult.Error(result.error)
        }
    }
}
