package com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.theme.buttonBoldTextStyle

@Composable
fun ContinueButton(
    onClickContinue: () -> Unit,
) {
    Button(
        colors = ButtonDefaults.buttonColors().copy(
            containerColor = accentYellowPrimary,
        ),
        onClick = onClickContinue,
        modifier = Modifier
            .height(48.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.button_continue),
            style = buttonBoldTextStyle,
            color = neutralBlack
        )
    }
}
