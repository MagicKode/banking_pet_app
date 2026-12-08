package com.andersenlab.easyfin.datastore.data.mapper

import com.andersenlab.easyfin.core.domain.model.Photo
import com.andersenlab.easyfin.core.domain.model.parseToEnum
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoEntity
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoType

fun PhotoEntity.toDomain(): Photo {
    return Photo(
        url = url,
        photoType = photoType.stringValue,
        originalFilename = originalFilename,
        contentType = contentType,
        fileSize = fileSize,
    )
}

fun Photo.toEntity(): PhotoEntity {
    return PhotoEntity(
        url = url,
        photoType = parseToEnum(
            photoType,
            PhotoType.UNKNOWN
        ),
        originalFilename = originalFilename,
        contentType = contentType,
        fileSize = fileSize,
    )
}
