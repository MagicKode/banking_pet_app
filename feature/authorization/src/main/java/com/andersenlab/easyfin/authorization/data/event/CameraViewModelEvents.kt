package com.andersenlab.easyfin.authorization.data.event

import android.graphics.Bitmap
import com.andersenlab.easyfin.authorization.data.CameraScreens

interface CameraViewModelEvents {
    fun getPhoto(newPhoto: Bitmap?, screen: CameraScreens)
    fun updateIsPhotoUploadedState()
    fun updateIsUploadErrorState()
    fun onSendFrontDocumentPhoto()
    fun onSendBackDocumentPhoto()
    fun onSendSelfiePhoto()
}
