package com.andersenlab.easyfin.uikit.buttons

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.andersenlab.easyfin.uikit.theme.buttonRegularTextStyle

@Composable
fun EFTextButton(
    buttonText: String,
    isEnabled: Boolean,
    onClick: () -> Unit,
) {
    TextButton(
        enabled = isEnabled,
        onClick = onClick,
        modifier = buttonModifier
    ) {
        Text(
            text = buttonText,
            color = if (isEnabled) accentGrayPrimary else accentGraySecondary,
            style = buttonRegularTextStyle
        )
    }
}
