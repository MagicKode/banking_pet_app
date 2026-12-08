package com.andersenlab.easyfin.core.domain.model

data class Photo(
    val url: String,
    val photoType: String,
    val originalFilename: String,
    val contentType: String,
    val fileSize: Int,
)
