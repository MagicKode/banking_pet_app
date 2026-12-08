package com.andersenlab.easyfin.authorization.data.model.dto

data class PhotoResponse(
    val url: String,
    val photoType: String,
    val originalFilename: String,
    val contentType: String,
    val fileSize: Int,
)
