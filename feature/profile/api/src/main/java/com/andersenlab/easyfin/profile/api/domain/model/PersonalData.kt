package com.andersenlab.easyfin.profile.api.domain.model

data class PersonalData(
    val personalInfo: ClientPersonalInformation,
    val address: ClientResidentialAddress,
    val idDocument: ClientIdDocumentData,
    val contact: ClientContactInformation
)
