package com.andersenlab.easyfin.authorization.presentation

import androidx.camera.core.CameraSelector
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.data.CameraScreens
import com.andersenlab.easyfin.authorization.presentation.compose.camera.IdInstructionsScreen
import com.andersenlab.easyfin.authorization.presentation.compose.camera.IdPreviewOverlay
import com.andersenlab.easyfin.authorization.presentation.compose.camera.SelfieInstructionsScreen
import com.andersenlab.easyfin.authorization.presentation.compose.camera.SelfiePreviewOverlay
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.PreviewScreen
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.UploadScreen
import com.andersenlab.easyfin.authorization.presentation.viewmodel.CameraViewModel

@Composable
fun CameraNavScreen(
    onClickBack: () -> Unit,
    onNavigateToPhone: () -> Unit,
) {

    val context = LocalContext.current
    val controller = remember {
        LifecycleCameraController(context).apply {
            setEnabledUseCases(
                CameraController.IMAGE_CAPTURE
            )
        }
    }
    val viewModel: CameraViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    val cameraNavController = rememberNavController()

    NavHost(
        navController = cameraNavController,
        startDestination = CameraScreens.ID_INSTRUCTIONS.name,
    ) {

        composable(CameraScreens.ID_INSTRUCTIONS.name) {
            IdInstructionsScreen(
                onClickBack = { onClickBack() }, // fill after merging with other screens of 1.7
                onClickContinue = { cameraNavController.navigate(CameraScreens.ID_FRONT_PREVIEW.name) }
            )
        }

        composable(
            route = CameraScreens.ID_FRONT_PREVIEW.name,
            exitTransition = { fadeOut(animationSpec = tween(0)) }
        ) {
            PreviewScreen(
                context = context,
                controller = controller,
                onClickBack = { cameraNavController.navigateUp() },
                onClickTakePhoto = { photo ->
                    viewModel.getPhoto(photo, CameraScreens.ID_FRONT_PREVIEW)
                    cameraNavController.navigate(CameraScreens.ID_FRONT_UPLOAD.name)
                },
                isCropped = true,
                overlayShapeContent = {
                    IdPreviewOverlay(
                        underlyingIconId = R.drawable.flip_to_front,
                        underlyingTextId = R.string.camera_place_the_front_side_of_your_id
                    )
                }
            )
        }

        composable(
            route = CameraScreens.ID_FRONT_UPLOAD.name,
            enterTransition = { fadeIn(animationSpec = tween(0)) }
        ) {
            UploadScreen(
                updateIsPhotoUploadedState = viewModel::updateIsPhotoUploadedState,
                updateIsUploadError = viewModel::updateIsUploadErrorState,
                sendPhoto = viewModel::onSendFrontDocumentPhoto,
                isPhotoUploaded = state.isPhotoUploaded,
                isUploadError = state.isUploadError,
                photo = state.idPhotoFront,
                titleText = stringResource(R.string.camera_verify_your_id_document),
                bodyText = stringResource(R.string.camera_please_ensure_that_your_details),
                onClickBack = { cameraNavController.navigateUp() },
                goToNextScreen = { cameraNavController.navigate(CameraScreens.ID_BACK_PREVIEW.name) }
            )
        }

        composable(
            route = CameraScreens.ID_BACK_PREVIEW.name,
            exitTransition = { fadeOut(animationSpec = tween(0)) }
        ) {
            PreviewScreen(
                context = context,
                controller = controller,
                onClickBack = { cameraNavController.navigateUp() },
                onClickTakePhoto = { photo ->
                    viewModel.getPhoto(photo, CameraScreens.ID_BACK_PREVIEW)
                    cameraNavController.navigate(CameraScreens.ID_BACK_UPLOAD.name)
                },
                isCropped = true,
                overlayShapeContent = {
                    IdPreviewOverlay(
                        underlyingIconId = R.drawable.flip_to_back,
                        underlyingTextId = R.string.camera_place_the_back_side_of_your_id
                    )
                }
            )
        }

        composable(
            route = CameraScreens.ID_BACK_UPLOAD.name,
            enterTransition = { fadeIn(animationSpec = tween(0)) }
        ) {
            UploadScreen(
                updateIsPhotoUploadedState = viewModel::updateIsPhotoUploadedState,
                updateIsUploadError = viewModel::updateIsUploadErrorState,
                sendPhoto = viewModel::onSendBackDocumentPhoto,
                isPhotoUploaded = state.isPhotoUploaded,
                isUploadError = state.isUploadError,
                photo = state.idPhotoBack,
                titleText = stringResource(R.string.camera_verify_your_id_document),
                bodyText = stringResource(R.string.camera_please_ensure_that_your_details),
                onClickBack = { cameraNavController.navigateUp() },
                goToNextScreen = { cameraNavController.navigate(CameraScreens.SELFIE_INSTRUCTIONS.name) },
            )
        }

        composable(CameraScreens.SELFIE_INSTRUCTIONS.name) {
            SelfieInstructionsScreen(
                onClickBack = {
                    controller.cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
                    cameraNavController.navigateUp()
                },
                onClickContinue = {
                    controller.cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA
                    cameraNavController.navigate(CameraScreens.SELFIE_PREVIEW.name)
                }
            )
        }

        composable(
            route = CameraScreens.SELFIE_PREVIEW.name,
            exitTransition = { fadeOut(animationSpec = tween(0)) }
        ) {
            PreviewScreen(
                context = context,
                controller = controller,
                onClickBack = { cameraNavController.navigateUp() },
                onClickTakePhoto = { photo ->
                    viewModel.getPhoto(photo, CameraScreens.SELFIE_PREVIEW)
                    cameraNavController.navigate(CameraScreens.SELFIE_UPLOAD.name)
                },
                isCropped = false,
                overlayShapeContent = { SelfiePreviewOverlay() }
            )
        }

        composable(
            route = CameraScreens.SELFIE_UPLOAD.name,
            enterTransition = { fadeIn(animationSpec = tween(0)) }
        ) {
            UploadScreen(
                updateIsPhotoUploadedState = viewModel::updateIsPhotoUploadedState,
                updateIsUploadError = viewModel::updateIsUploadErrorState,
                sendPhoto = viewModel::onSendSelfiePhoto,
                isPhotoUploaded = state.isPhotoUploaded,
                isUploadError = state.isUploadError,
                photo = state.selfiePhoto,
                titleText = stringResource(R.string.camera_take_a_selfie),
                bodyText = stringResource(R.string.camera_face_is_visible),
                onClickBack = { cameraNavController.navigateUp() },
                goToNextScreen = { onNavigateToPhone.invoke() }
            )
        }
    }
}
