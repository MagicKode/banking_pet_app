package com.andersenlab.easyfin.profile.api.data.mapper

import com.andersenlab.easyfin.profile.api.data.model.PersonalDataResponse
import com.andersenlab.easyfin.profile.api.domain.model.PersonalData

internal fun PersonalDataResponse.toPersonalData(): PersonalData {
    return PersonalData(
        personalInfo = clientPersonalInformation.toClientPersonalInformation(),
        address = clientResidentialAddress.toClientResidentialAddress(),
        idDocument = clientIdDocumentData.toClientIdDocumentData(),
        contact = clientContactInformation.toClientContactInformation()
    )
}
