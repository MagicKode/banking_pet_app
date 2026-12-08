package com.andersenlab.easyfin.profile.api.data.model

data class ClientIdDocumentDataResponse(
    val documentType: String?,
    val issuingCountry: String?,
    val documentNumber: String?,
    val issueDate: String?,
    val expiryDate: String?,
)
