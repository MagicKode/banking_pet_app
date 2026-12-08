package com.andersenlab.easyfin.profile.api.domain.model

data class ClientIdDocumentData(
    val documentType: String?,
    val issuingCountry: String?,
    val documentNumber: String?,
    val issueDate: String?,
    val expiryDate: String?,
)
