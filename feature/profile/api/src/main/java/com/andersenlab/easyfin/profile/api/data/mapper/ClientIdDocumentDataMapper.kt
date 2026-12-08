package com.andersenlab.easyfin.profile.api.data.mapper

import com.andersenlab.easyfin.profile.api.data.model.ClientIdDocumentDataResponse
import com.andersenlab.easyfin.profile.api.domain.model.ClientIdDocumentData

internal fun ClientIdDocumentDataResponse.toClientIdDocumentData() =
    ClientIdDocumentData(
        documentType = this.documentType ?: "UNKNOWN",
        issuingCountry = this.issuingCountry ?: "",
        documentNumber = this.documentNumber ?: "",
        issueDate = this.issueDate ?: "",
        expiryDate = this.expiryDate ?: "",
    )
