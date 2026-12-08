package com.andersenlab.easyfin.profile.api.data.repository

import com.andersenlab.easyfin.core.data.utils.apiExecute
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.profile.api.data.api.PersonalDataService
import com.andersenlab.easyfin.profile.api.data.mapper.toPersonalData
import com.andersenlab.easyfin.profile.api.domain.model.PersonalData
import com.andersenlab.easyfin.profile.api.domain.repository.PersonalDataRepository
import javax.inject.Inject

internal class PersonalDataRepositoryImpl @Inject constructor(
    private val api: PersonalDataService
) : PersonalDataRepository {

    override suspend fun getPersonalData(pesel: String): Result<PersonalData, RootError> =
        apiExecute { api.getPersonalData(pesel) }
            .map { it.toPersonalData() }
}
