package com.andersenlab.easyfin.authorization.presentation.compose.camera

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import android.Manifest
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons.BackButton
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons.ContinueButton
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.uikit.theme.helpTextStyle
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun IdInstructionsScreen(
    onClickBack: () -> Unit,
    onClickContinue: () -> Unit,
) {
    val context = LocalContext.current
    val cameraPermissionState = rememberPermissionState(Manifest.permission.CAMERA)

    val requestPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            onClickContinue()
        } else {
            Toast.makeText(context, R.string.camera_please_allow_permissions, Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // uncomment after merging with other US 1.7.1 screens
        BackButton(
            isWhite = false,
            onClick = onClickBack
        )

        Text(
            text = stringResource(R.string.camera_verify_your_id_document),
            style = h3HeadlineMediumTextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(vertical = 24.dp)
        )

        Text(
            text = stringResource(R.string.camera_please_take_two_photos),
            style = body1TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(bottom = 16.dp)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(R.drawable.id_card),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .padding(bottom = 8.dp),
            )

            Text(
                text = stringResource(R.string.camera_an_example_of_an_id_document),
                style = helpTextStyle,
                color = neutralBlack
            )
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        ContinueButton(
            onClickContinue = {
                if (!cameraPermissionState.status.isGranted) {
                    requestPermissionLauncher.launch(Manifest.permission.CAMERA)
                } else {
                    onClickContinue()
                }
            }
        )
    }
}
