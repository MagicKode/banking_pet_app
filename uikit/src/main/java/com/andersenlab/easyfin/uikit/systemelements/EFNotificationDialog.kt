package com.andersenlab.easyfin.uikit.systemelements

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.buttonBoldTextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineRegularTextStyle

@Composable
fun EFNotificationDialog(
    spacerSize: Dp = 48.dp,
    titleText: String = "",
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
                color = accentGrayPrimary,
            )

            Spacer(
                modifier = Modifier.height(spacerSize)
            )

            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = accentYellowPrimary,
                ),
                onClick = onCloseDialog,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(bottom = 16.dp)
            ) {
                Text(
                    text = buttonText,
                    color = accentGrayPrimary,
                    style = buttonBoldTextStyle
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun EFNotificationDialogPreview() {
    EFNotificationDialog(
        titleText = "Button title",
        bodyText = "button body",
        buttonText = "Ok",
        onCloseDialog = {}
    )
}
