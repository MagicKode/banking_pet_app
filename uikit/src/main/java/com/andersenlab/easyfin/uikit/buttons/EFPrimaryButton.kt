package com.andersenlab.easyfin.uikit.buttons

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowSecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.andersenlab.easyfin.uikit.theme.buttonBoldTextStyle

@Composable
fun EFPrimaryButton(
    buttonText: String,
    isEnabled: Boolean,
    onClick: () -> Unit,
) {
    Button(
        colors = ButtonDefaults.buttonColors(
            containerColor = accentYellowPrimary,
            disabledContainerColor = accentYellowSecondary
        ),
        enabled = isEnabled,
        onClick = onClick,
        modifier = buttonModifier
    ) {
        Text(
            text = buttonText,
            color = if (isEnabled) neutralBlack else accentGrayPrimary,
            style = buttonBoldTextStyle
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun EFFPrimaryButtonButtonPreview() {
    EFPrimaryButton(
        buttonText = "PrimaryBtn",
        isEnabled = false,
        onClick = { },
    )
}
