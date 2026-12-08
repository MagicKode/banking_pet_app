package com.andersenlab.easyfin.uikit.buttons

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.buttonBoldTextStyle

@Composable
fun EFSecondaryButton(
    buttonText: String,
    isEnabled: Boolean,
    onClick: () -> Unit,
) {
    // We use Box + TextButton to show ripple effect onClick. Using regular Button with white color disables it.
    Box(
        modifier = Modifier.background(
            color = Color.White
        )
    ) {
        TextButton(
            enabled = isEnabled,
            onClick = onClick,
            modifier = buttonModifier.border(
                width = 1.dp,
                color = if (isEnabled) accentGrayTetriary else accentGrayExtraLight,
                shape = CircleShape
            )
        ) {
            Text(
                text = buttonText,
                color = if (isEnabled) neutralBlack else accentGraySecondary,
                style = buttonBoldTextStyle
            )
        }
    }
}
