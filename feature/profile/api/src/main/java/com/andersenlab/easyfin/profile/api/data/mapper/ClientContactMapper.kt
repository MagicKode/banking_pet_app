package com.andersenlab.easyfin.profile.api.data.mapper

import com.andersenlab.easyfin.profile.api.data.model.ClientContactInformationResponse
import com.andersenlab.easyfin.profile.api.domain.model.ClientContactInformation

internal fun ClientContactInformationResponse.toClientContactInformation() =
    ClientContactInformation(
        phone = phoneNumber,
        email = email
    )
