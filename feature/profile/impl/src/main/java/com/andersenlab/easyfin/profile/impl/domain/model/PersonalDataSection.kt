package com.andersenlab.easyfin.profile.impl.domain.model

data class PersonalDataSection(
    val personalDataSubgroup: PersonalDataSubgroup,
    val personalDataItems: List<LabeledValue>,
)
