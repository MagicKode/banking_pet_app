package com.andersenlab.easyfin.profile.api.domain.repository

import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.profile.api.domain.model.PersonalData

interface PersonalDataRepository {
    suspend fun getPersonalData(pesel: String): Result<PersonalData, RootError>
}
