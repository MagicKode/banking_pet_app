package com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Matrix
import android.util.Log
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons.BackButton

@Composable
fun PreviewScreen(
    context: Context,
    controller: LifecycleCameraController,
    onClickBack: () -> Unit,
    onClickTakePhoto: (Bitmap) -> Unit,
    isCropped: Boolean,
    overlayShapeContent: @Composable () -> Unit,
) {
    Box {
        val lifecycleOwner = LocalLifecycleOwner.current
        AndroidView(
            factory = {
                PreviewView(it).apply {
                    this.controller = controller
                    controller.bindToLifecycle(lifecycleOwner)
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        overlayShapeContent()

        BackButton(
            isWhite = true,
            onClick = onClickBack,
            modifier = Modifier.padding(16.dp)
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
                .size(60.dp)
                .clip(CircleShape)
                .clickable(
                    onClick = {
                        takePhoto(
                            context = context,
                            controller = controller,
                            onPhotoTaken = { onClickTakePhoto(it) },
                            isCropped = isCropped
                        )
                    }
                )
                .border(4.dp, neutralWhite, CircleShape)
                .padding(6.dp)
                .background(neutralWhite, CircleShape)
        )
    }
}

private fun takePhoto(
    context: Context,
    controller: LifecycleCameraController,
    onPhotoTaken: (photo: Bitmap) -> Unit,
    isCropped: Boolean
) {
    controller.takePicture(
        ContextCompat.getMainExecutor(context),
        object : ImageCapture.OnImageCapturedCallback() {
            override fun onCaptureSuccess(image: ImageProxy) {
                super.onCaptureSuccess(image)

                val rotationMatrix = Matrix().apply {
                    postRotate(image.imageInfo.rotationDegrees.toFloat())
                    // in case of encountering an OutOfMemoryError:
                    // postScale(0.5f, 0.5f)
                }

                val rotatedBitmap = Bitmap.createBitmap(
                    image.toBitmap(),
                    0,
                    0,
                    image.width,
                    image.height,
                    rotationMatrix,
                    true
                )

                val idHeight = rotatedBitmap.height / 3
                val idWidth = (idHeight * 1.5).toInt()

                if (isCropped) {
                    val croppedMatrix = Matrix()

                    val croppedBitmap = Bitmap.createBitmap(
                        rotatedBitmap,
                        (rotatedBitmap.width - idWidth) / 2,
                        idHeight,
                        idWidth,
                        idHeight,
                        croppedMatrix,
                        true
                    )

                    onPhotoTaken(croppedBitmap)
                } else {
                    onPhotoTaken(rotatedBitmap)
                }
            }

            override fun onError(exception: ImageCaptureException) {
                super.onError(exception)
                Log.e("Camera", "Couldn't take photo: ", exception)
            }
        }
    )
}
