package com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineRegularTextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun PhotoUploadedDialog(
    titleText: String,
    bodyText: String,
    buttonText: String,
    onCloseDialog: () -> Unit,
) {
    Dialog(
        onDismissRequest = onCloseDialog
    ) {
        Column(
            modifier = Modifier
                .background(neutralWhite, RoundedCornerShape(24.dp))
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = titleText,
                style = h3HeadlineRegularTextStyle,
                color = neutralBlack,
                modifier = Modifier
                    .padding(top = 24.dp, bottom = 16.dp)
            )

            Text(
                text = bodyText,
                style = body2TextStyle,
                color = neutralBlack,
            )

            Spacer(
                modifier = Modifier.height(48.dp)
            )

            TextButton(
                onClick = onCloseDialog,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(bottom = 16.dp)
            ) {
                Text(
                    text = buttonText,
                    style = s2SubtitleTextStyle,
                    color = accentYellowPrimary,
                )
            }
        }
    }
}
