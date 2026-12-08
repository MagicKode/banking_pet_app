package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.profile.api.domain.model.PersonalData
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSection

internal data class PersonalDataState(
    val sections: List<PersonalDataSection> = emptyList(),
    val isLoading: Boolean = false,
    val personalData: PersonalData? = null,
    val error: RootError? = null
)
