package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class DocumentRequest(
    @SerializedName("documentType")
    val documentType: String,
    @SerializedName("documentNumber")
    val documentNumber: String,
    @SerializedName("issuingCountry")
    val issuingCountry: String,
    @SerializedName("issueDate")
    val issueDate: String,
    @SerializedName("expiryDate")
    val expiryDate: String,
    @SerializedName("documentPhotos")
    val documentPhotos: List<PhotoRequest>
)
