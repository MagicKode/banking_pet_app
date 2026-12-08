package com.andersenlab.easyfin.authorization.presentation.firstlogin.screens

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.core.RegexPatterns.EMAIL
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.authorization.R

@Composable
fun UpdateEmailScreen(
    onClickBack: () -> Unit,
    onClickContinue: () -> Unit,
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(bottom = 16.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { focusManager.clearFocus() }
    ) {
        EFBackButton(
            onClick = onClickBack,
            modifier = Modifier.offset(x = (-16).dp)
        )

        Text(
            text = stringResource(R.string.signup_update_email),
            style = h3HeadlineMediumTextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(top = 24.dp)
        )

        Text(
            text = stringResource(R.string.signup_please_enter_a_new_email_address),
            style = body1TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 32.dp)
        )

        val emailState = rememberTextFieldState()
        var emailHasFocus by remember { mutableStateOf(false) }
        val isError =
            emailState.text.isNotEmpty() &&
            !emailState.text.matches(EMAIL.toRegex())

        EFStandardInput(
            state = emailState,
            label = stringResource(R.string.signup_email),
            placeholder = stringResource(R.string.signup_enter_email),
            supportingText = stringResource(R.string.signup_email_is_not_valid),
            isError = isError && !emailHasFocus,
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { emailHasFocus = it.isFocused }
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        EFPrimaryButton(
            buttonText = stringResource(R.string.button_continue),
            isEnabled = true,
            onClick = { if (!isError) onClickContinue() else focusManager.clearFocus() },
        )
    }
}
