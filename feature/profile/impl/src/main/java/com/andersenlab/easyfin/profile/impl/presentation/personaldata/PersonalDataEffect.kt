package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSubgroup

internal sealed interface PersonalDataEffect {
    data object NavigateBack : PersonalDataEffect
    data class NavigateToSubgroup(val subgroup: PersonalDataSubgroup) : PersonalDataEffect
}
