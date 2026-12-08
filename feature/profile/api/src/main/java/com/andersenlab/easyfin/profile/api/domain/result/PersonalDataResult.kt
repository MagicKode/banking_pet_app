package com.andersenlab.easyfin.profile.api.domain.result

import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.profile.api.domain.model.PersonalData

sealed class PersonalDataResult {
    data class Success(val data: PersonalData) : PersonalDataResult()
    data class Error(val error: RootError) : PersonalDataResult()
}
