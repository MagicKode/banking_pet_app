package com.andersenlab.easyfin.authorization.data.mapper

import com.andersenlab.easyfin.authorization.data.model.dto.PhotoResponse
import com.andersenlab.easyfin.core.domain.model.Photo

internal fun PhotoResponse.toPhoto(): Photo {
    return Photo(
        url = this.url,
        photoType = this.photoType,
        originalFilename = this.originalFilename,
        contentType = this.contentType,
        fileSize = this.fileSize
    )
}
