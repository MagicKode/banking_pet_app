package com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons.BackButton
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.buttonBoldTextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle

@Composable
fun UploadScreen(
    updateIsPhotoUploadedState: () -> Unit,
    updateIsUploadError: () -> Unit,
    sendPhoto: () -> Unit,
    isPhotoUploaded: Boolean,
    isUploadError: Boolean,
    photo: Bitmap?,
    titleText: String,
    bodyText: String,
    onClickBack: () -> Unit,
    goToNextScreen: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        BackButton(
            isWhite = false,
            onClick = onClickBack
        )

        Text(
            text = titleText,
            style = h3HeadlineMediumTextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(vertical = 24.dp)
        )

        Text(
            text = bodyText,
            style = body1TextStyle,
            color = neutralBlack,
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(vertical = 16.dp)
                .fillMaxWidth()
                .weight(1f)
        ) {
            photo?.let {
                Image(
                    bitmap = photo.asImageBitmap(),
                    contentDescription = null,
                    contentScale = ContentScale.Inside,
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                )
            }

            Spacer(
                modifier = Modifier.weight(1f)
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Button(
                colors = ButtonDefaults.buttonColors().copy(
                    containerColor = accentYellowPrimary,
                ),
                onClick = sendPhoto,
                modifier = Modifier
                    .height(48.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = stringResource(R.string.camera_upload_a_photo),
                    style = buttonBoldTextStyle,
                    color = neutralBlack
                )
            }

            Button(
                colors = ButtonDefaults.buttonColors().copy(
                    containerColor = neutralWhite,
                ),
                onClick = onClickBack,
                modifier = Modifier
                    .height(48.dp)
                    .fillMaxWidth()
                    .border(1.dp, accentGrayTetriary, CircleShape)
            ) {
                Text(
                    text = stringResource(R.string.camera_retake_a_photo),
                    style = buttonBoldTextStyle,
                    color = neutralBlack
                )
            }
        }
    }

    if (isPhotoUploaded) {
        PhotoUploadedDialog(
            titleText = stringResource(R.string.camera_photo_uploaded_title),
            bodyText = stringResource(R.string.camera_photo_uploaded_text),
            buttonText = stringResource(R.string.camera_ok),
            onCloseDialog = {
                updateIsPhotoUploadedState()
                goToNextScreen()
            }
        )
    }

    if (isUploadError) {
        PhotoUploadedDialog(
            titleText = stringResource(R.string.camera_error1_title),
            bodyText = stringResource(R.string.camera_error1_body),
            buttonText = stringResource(R.string.camera_ok),
            onCloseDialog = {
                updateIsUploadError()
            }
        )
    }
}
