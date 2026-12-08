package com.andersenlab.easyfin.authorization.presentation.viewmodel

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.data.CameraScreens
import com.andersenlab.easyfin.authorization.data.event.CameraViewModelEvents
import com.andersenlab.easyfin.authorization.domain.usecase.SendBackDocumentPhotoUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.SendFrontDocumentPhotoUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.SendSelfiePhotoUseCase
import com.andersenlab.easyfin.authorization.presentation.state.CameraScreensState
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import com.andersenlab.easyfin.core.domain.model.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import timber.log.Timber
import java.io.ByteArrayOutputStream
import javax.inject.Inject

@HiltViewModel
internal class CameraViewModel @Inject constructor(
    private val sendFrontDocumentPhotoUseCase: SendFrontDocumentPhotoUseCase,
    private val sendBackDocumentPhotoUseCase: SendBackDocumentPhotoUseCase,
    private val sendSelfiePhotoUseCase: SendSelfiePhotoUseCase,
) : ViewModel(), CameraViewModelEvents {

    private val _state = MutableStateFlow(CameraScreensState())
    val state = _state.asStateFlow()

    override fun getPhoto(newPhoto: Bitmap?, screen: CameraScreens) {
        when (screen) {
            CameraScreens.ID_FRONT_PREVIEW -> _state.update { it.copy(idPhotoFront = newPhoto) }
            CameraScreens.ID_BACK_PREVIEW -> _state.update { it.copy(idPhotoBack = newPhoto) }
            else -> _state.update { it.copy(selfiePhoto = newPhoto) }
        }
    }

    private fun compressBitmapToTargetSize(
        bitmap: Bitmap,
        targetSizeBytes: Int = 5 * 1024 * 1024,
        maxWidth: Int = 1024,
        maxHeight: Int = 1024,
        initialQuality: Int = 100,
        qualityStep: Int = 5
    ): ByteArray {

        val ratio = minOf(
            maxWidth.toDouble() / bitmap.width,
            maxHeight.toDouble() / bitmap.height,
            1.0
        )
        val scaledBitmap = if (ratio < 1.0) {
            Bitmap.createScaledBitmap(bitmap, (bitmap.width * ratio).toInt(), (bitmap.height * ratio).toInt(), true)
        } else {
            bitmap
        }

        var quality = initialQuality
        var stream = ByteArrayOutputStream()
        scaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, stream)
        var byteArray = stream.toByteArray()

        while (byteArray.size > targetSizeBytes && quality > qualityStep) {
            quality -= qualityStep
            stream.reset()
            scaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, stream)
            byteArray = stream.toByteArray()
        }

        return byteArray
    }

    private fun createMultipartPhoto(photoBytes: ByteArray): MultipartBody.Part {
        val mediaType = "image/jpeg".toMediaTypeOrNull()
        val requestBody = photoBytes.toRequestBody(mediaType)
        return MultipartBody.Part.createFormData("photoFile", "photo.jpg", requestBody)
    }

    override fun updateIsPhotoUploadedState() {
        _state.update {
            it.copy(isPhotoUploaded = !state.value.isPhotoUploaded)
        }
    }

    override fun updateIsUploadErrorState() {
        _state.update {
            it.copy(isUploadError = !state.value.isUploadError)
        }
    }

    override fun onSendFrontDocumentPhoto() {
        val photoBitmap = state.value.idPhotoFront ?: run {
            Timber.e("No front photo, no dispatch possible")
            return
        }
        val photoBytes = compressBitmapToTargetSize(photoBitmap)
        val multipartPhoto = createMultipartPhoto(photoBytes)

        viewModelScope.launch {
            when (val response = sendFrontDocumentPhotoUseCase.invoke(multipartPhoto)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(photoFront = response.data.copy())
                    }
                    updateIsPhotoUploadedState()
                }

                is Result.Error -> {
                    when (response.error) {
                        NetworkError.VALIDATION_FAILED -> Timber.d("Invalid file type or size")
                        NetworkError.INCORRECT_FORMAT -> Timber.d("Incorrect content format")
                        else -> Timber.d("Unknown error")
                    }
                    updateIsUploadErrorState()
                }
            }
        }
    }

    override fun onSendBackDocumentPhoto() {
        val photoBitmap = state.value.idPhotoBack ?: run {
            Timber.e("No back photo, no dispatch possible")
            return
        }
        val photoBytes = compressBitmapToTargetSize(photoBitmap)
        val multipartPhoto = createMultipartPhoto(photoBytes)

        viewModelScope.launch {
            when (val response = sendBackDocumentPhotoUseCase.invoke(multipartPhoto)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(photoBack = response.data.copy())
                    }
                    updateIsPhotoUploadedState()
                }

                is Result.Error -> {
                    when (response.error) {
                        NetworkError.VALIDATION_FAILED -> Timber.d("Invalid file type or size")
                        NetworkError.INCORRECT_FORMAT -> Timber.d("Incorrect content format")
                        else -> Timber.d("Unknown error")
                    }
                    updateIsUploadErrorState()
                }
            }
        }
    }

    override fun onSendSelfiePhoto() {
        val photoBitmap = state.value.selfiePhoto ?: run {
            Timber.e("No selfie photo, no dispatch possible")
            return
        }
        val photoBytes = compressBitmapToTargetSize(photoBitmap)
        val multipartPhoto = createMultipartPhoto(photoBytes)

        viewModelScope.launch {
            when (val response = sendSelfiePhotoUseCase.invoke(multipartPhoto)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(photoSelfie = response.data.copy())
                    }
                    updateIsPhotoUploadedState()
                }

                is Result.Error -> {
                    when (response.error) {
                        NetworkError.VALIDATION_FAILED -> Timber.d("Invalid file type or size")
                        NetworkError.INCORRECT_FORMAT -> Timber.d("Incorrect content format")
                        else -> Timber.d("Unknown error")
                    }
                    updateIsUploadErrorState()
                }
            }
        }
    }
}
