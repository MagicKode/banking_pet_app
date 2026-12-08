package com.andersenlab.easyfin.profile.impl.domain.model

import androidx.annotation.StringRes
import com.andersenlab.easyfin.profile.impl.R

enum class PersonalDataSubgroup(
    @StringRes val titleRes: Int,
) {
    PERSONAL_INFORMATION(R.string.personal_information),
    ID_DOCUMENT_DATA(R.string.id_document_data),
    ADDRESS_INFORMATION(R.string.address_information),
    CONTACT_INFORMATION(R.string.contact_information)
}
