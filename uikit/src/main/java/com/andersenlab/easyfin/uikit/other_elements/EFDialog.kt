package com.andersenlab.easyfin.uikit.other_elements

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
fun EFDialog(
    titleText: String,
    bodyText: String,
    buttonDeclineText: String,
    onDecline: () -> Unit,
    buttonAcceptText: String? = null,
    onAccept: () -> Unit = { },
) {
    Dialog(
        onDismissRequest = onDecline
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

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(bottom = 16.dp)
            ) {
                TextButton(
                    onClick = onDecline,
                ) {
                    Text(
                        text = buttonDeclineText,
                        style = s2SubtitleTextStyle,
                        color = accentYellowPrimary,
                    )
                }

                buttonAcceptText?.let {
                    TextButton(
                        onClick = onAccept,
                    ) {
                        Text(
                            text = buttonAcceptText,
                            style = s2SubtitleTextStyle,
                            color = accentYellowPrimary,
                        )
                    }
                }
            }
        }
    }
}
