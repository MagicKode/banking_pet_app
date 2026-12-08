package com.andersenlab.easyfin.authorization.presentation.successsignup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineRegularTextStyle
import com.andersenlab.easyfin.uikit.R as UiKitR
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.ui.text.style.TextAlign

@Composable
internal fun SuccessSignUpScreen(
    navigateToLoginScreen: () -> Unit,
) {
    SuccessSignUpContent(navigateToLoginScreen = navigateToLoginScreen)
}

@Composable
private fun SuccessSignUpContent(
    navigateToLoginScreen: () -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(neutralWhite)
            .padding(16.dp),
    ) {
        Text(
            text = stringResource(R.string.success_sign_up_screen_header),
            style = h3HeadlineMediumTextStyle,
            modifier = Modifier.padding(top = 72.dp, bottom = 50.dp),
        )
        Text(
            text = stringResource(R.string.success_sign_up_screen_body),
            style = h3HeadlineRegularTextStyle,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 50.dp),
        )
        Box {
            Icon(
                painter = painterResource(UiKitR.drawable.ic_checkmark_on_green_background),
                contentDescription = stringResource(UiKitR.string.icon_checkmark_on_green_background_description),
                tint = Color.Unspecified,
                modifier = Modifier.size(126.dp),
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        EFPrimaryButton(
            buttonText = stringResource(UiKitR.string.common_continue),
            isEnabled = true,
            onClick = { navigateToLoginScreen() },
        )
    }
}

@Preview
@Composable
private fun SuccessSignUpPreview() {
    SuccessSignUpScreen(navigateToLoginScreen = {})
}
