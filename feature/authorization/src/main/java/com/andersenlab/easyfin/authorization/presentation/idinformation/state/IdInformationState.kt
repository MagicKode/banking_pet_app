package com.andersenlab.easyfin.authorization.presentation.idinformation.state

import androidx.compose.runtime.Stable
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownListItemClass
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Stable
data class IdInformationState(
    val passportCountry: String = "",
    val idDocumentType: String = "",
    val documentNumber: String = "",
    val issueDate: String = "",
    val expiryDate: String = "",

    val selectedDocumentType: String? = null,
    val documentTypeItems: ImmutableList<EFDropdownListItemClass> = persistentListOf(),
    val isSelectedCountryValid: Boolean = true,
    val isShowDocIDNotification: Boolean = false,
    val isIssueDateValid: Boolean = true,
    val isExpiryDateValid: Boolean = true,
    val isDropdownOpen: Boolean = false,
    val isIdNumberValid: Boolean = true,
    val isActiveButton: Boolean = false,
)
