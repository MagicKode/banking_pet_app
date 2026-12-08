package com.andersenlab.easyfin.uikit.systemelements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineRegularTextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun DialogWithCancelAndConfirm(
    titleText: String,
    bodyText: String,
    onCloseDialog: () -> Unit,
    onConfirmButton: () -> Unit,
) {
    Dialog(
        onDismissRequest = onCloseDialog,
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(24.dp))
                .background(neutralWhite)
                .padding(24.dp)
        ) {
            Text(
                text = titleText,
                style = h3HeadlineRegularTextStyle,
                color = neutralBlack,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = bodyText,
                style = body2TextStyle,
                color = accentGrayPrimary,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Spacer(modifier = Modifier.weight(0.4f))
                TextButton(onClick = onCloseDialog) {
                    Text(
                        text = stringResource(R.string.cancel),
                        style = s2SubtitleTextStyle,
                        color = accentYellowPrimary,
                    )
                }
                TextButton(onClick = onConfirmButton) {
                    Text(
                        text = stringResource(R.string.confirm),
                        style = s2SubtitleTextStyle,
                        color = accentYellowPrimary,
                    )
                }
            }
        }
    }
}
