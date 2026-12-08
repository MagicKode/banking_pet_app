package com.andersenlab.easyfin.authorization.presentation.residentialaddress.state

import androidx.compose.runtime.Stable
import com.andersenlab.easyfin.authorization.R

@Stable
data class ResidentialAddressState(
    val postcode: String = "",
    val streetName: String = "",
    val buildingNumber: String = "",
    val apartmentNumber: String = "",
    val city: String = "",
    val country: String = "",

    val isPostcodeValid: Boolean = true,
    val isStreetNameValid: Boolean = true,
    val isBuildingNumberValid: Boolean = true,
    val isApartmentNumberValid: Boolean = true,
    val isCityValid: Boolean = true,
    val errorText: Int = R.string.empty_string,
    val isActiveButton: Boolean = false,
)
