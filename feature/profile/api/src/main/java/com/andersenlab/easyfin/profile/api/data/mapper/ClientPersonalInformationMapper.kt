package com.andersenlab.easyfin.profile.api.data.mapper

import com.andersenlab.easyfin.profile.api.data.model.ClientPersonalInformationResponse
import com.andersenlab.easyfin.profile.api.domain.model.ClientPersonalInformation

internal fun ClientPersonalInformationResponse.toClientPersonalInformation() =
    ClientPersonalInformation(
        firstName = firstName,
        middleName = middleName,
        lastName = lastName,
        dateOfBirth = dateOfBirth,
        pesel = pesel
    )
