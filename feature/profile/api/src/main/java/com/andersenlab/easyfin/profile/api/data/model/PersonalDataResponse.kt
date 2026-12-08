package com.andersenlab.easyfin.profile.api.data.model

data class PersonalDataResponse(
    val clientPersonalInformation: ClientPersonalInformationResponse,
    val clientResidentialAddress: ClientResidentialAddressResponse,
    val clientIdDocumentData: ClientIdDocumentDataResponse,
    val clientContactInformation: ClientContactInformationResponse
)
