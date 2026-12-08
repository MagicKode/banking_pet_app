package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import com.andersenlab.easyfin.profile.api.domain.model.PersonalData
import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.profile.impl.domain.model.LabeledValue
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSubgroup
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSubgroup.CONTACT_INFORMATION
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSubgroup.ID_DOCUMENT_DATA
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSubgroup.PERSONAL_INFORMATION
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSection

internal fun providePersonalDataSection(data: PersonalData): List<PersonalDataSection> = listOf(
    PersonalDataSection(
        personalDataSubgroup = PERSONAL_INFORMATION,
        personalDataItems = listOf(
            LabeledValue(labelRes = R.string.first_name, data.personalInfo.firstName),
            LabeledValue(labelRes = R.string.middle_name, data.personalInfo.middleName ?: ""),
            LabeledValue(labelRes = R.string.last_name, data.personalInfo.lastName),
            LabeledValue(
                labelRes = R.string.date_of_birth,
                data.personalInfo.dateOfBirth,
                iconRes = R.drawable.ic_lock
            ),
            LabeledValue(labelRes = R.string.pesel_number, data.personalInfo.pesel, R.drawable.ic_lock)
        )
    ),
    PersonalDataSection(
        personalDataSubgroup = ID_DOCUMENT_DATA,
        personalDataItems = listOf(
            LabeledValue(labelRes = R.string.type_document, data.idDocument.documentType ?: ""),
            LabeledValue(labelRes = R.string.id_document_number, data.idDocument.documentNumber ?: ""),
            LabeledValue(labelRes = R.string.id_document_issuing_country, data.idDocument.issuingCountry ?: ""),
            LabeledValue(labelRes = R.string.issue_date, data.idDocument.issueDate ?: ""),
            LabeledValue(labelRes = R.string.expiry_date, data.idDocument.expiryDate ?: "")
        )
    ),
    PersonalDataSection(
        personalDataSubgroup = PersonalDataSubgroup.ADDRESS_INFORMATION,
        personalDataItems = listOf(
            LabeledValue(labelRes = R.string.postcode, data.address.postcode),
            LabeledValue(labelRes = R.string.street_name, data.address.street),
            LabeledValue(labelRes = R.string.building_house_number, data.address.buildingNumber),
            LabeledValue(labelRes = R.string.apartment_number, data.address.apartmentNumber ?: ""),
            LabeledValue(labelRes = R.string.city, data.address.city)
        )
    ),
    PersonalDataSection(
        personalDataSubgroup = CONTACT_INFORMATION,
        personalDataItems = listOf(
            LabeledValue(
                labelRes = R.string.phone_number,
                value = data.contact.phone,
                iconRes = R.drawable.ic_pl_flag
            ),
            LabeledValue(labelRes = R.string.email, data.contact.email)
        )
    )
)
