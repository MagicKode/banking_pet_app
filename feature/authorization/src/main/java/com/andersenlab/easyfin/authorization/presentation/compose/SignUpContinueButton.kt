package com.andersenlab.easyfin.authorization.presentation.compose

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowSecondary
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
fun SignUpContinueButton(
    modifier: Modifier = Modifier,
    text: String = stringResource(UiKitR.string.common_continue),
    onClick: () -> Unit,
    isEnabled: Boolean,
    containerColorActive: Color = accentYellowPrimary,
    containerColorInactive: Color = accentYellowSecondary,
    contentColor: Color = Color.Black,
    shape: RoundedCornerShape = RoundedCornerShape(24.dp),
    padding: Dp = 6.dp
) {
    Button(
        onClick = onClick,
        enabled = isEnabled,
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColorActive,
            disabledContainerColor = containerColorInactive,
            contentColor = contentColor
        ),
        shape = shape
    ) {
        Text(text, Modifier.padding(padding))
    }
}
