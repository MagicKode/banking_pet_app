package com.andersenlab.easyfin.authorization.presentation.state

import android.graphics.Bitmap
import com.andersenlab.easyfin.core.domain.model.Photo

data class CameraScreensState(
    val idPhotoFront: Bitmap? = null,
    val idPhotoBack: Bitmap? = null,
    val selfiePhoto: Bitmap? = null,
    val isPhotoUploaded: Boolean = false,
    val isUploadError: Boolean = false,

    val photoFront: Photo = Photo("", "", "", "", 0),
    val photoBack: Photo = Photo("", "", "", "", 0),
    val photoSelfie: Photo = Photo("", "", "", "", 0),
)
