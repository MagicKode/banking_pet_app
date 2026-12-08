package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSubgroup

internal sealed interface PersonalDataEvent {
    data object BackClicked : PersonalDataEvent
    data object OnDismissErrorDialog : PersonalDataEvent
    data class SubgroupClicked(val subgroup: PersonalDataSubgroup) : PersonalDataEvent
}
