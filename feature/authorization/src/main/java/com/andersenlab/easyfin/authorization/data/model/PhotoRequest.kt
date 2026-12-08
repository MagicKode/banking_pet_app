package com.andersenlab.easyfin.authorization.data.model

import com.google.gson.annotations.SerializedName

internal class PhotoRequest(
    @SerializedName("url")
    val url: String,
    @SerializedName("photoType")
    val photoType: String,
    @SerializedName("originalFilename")
    val originalFilename: String,
    @SerializedName("contentType")
    val contentType: String,
    @SerializedName("fileSize")
    val fileSize: Int
)
