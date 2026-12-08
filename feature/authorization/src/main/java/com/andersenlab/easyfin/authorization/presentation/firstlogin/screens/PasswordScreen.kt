package com.andersenlab.easyfin.authorization.presentation.firstlogin.screens

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.presentation.firstlogin.events.FirstLogInViewModelEvents
import com.andersenlab.easyfin.authorization.presentation.firstlogin.states.FirstLogInScreensState
import com.andersenlab.easyfin.authorization.presentation.firstlogin.widgets.PasswordInstructions
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.inputs.EFPasswordInput
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.authorization.R

@Composable
fun PasswordScreen(
    onClickBack: () -> Unit,
    onClickContinue: () -> Unit,
    events: FirstLogInViewModelEvents,
    state: FirstLogInScreensState
) {
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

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
            text = stringResource(R.string.signup_create_a_password),
            style = h3HeadlineMediumTextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(top = 24.dp)
        )

        Text(
            text = stringResource(R.string.signup_please_create_a_password),
            style = body1TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 32.dp)
        )

        val newPasswordState = rememberTextFieldState()
        var newPasswordHasFocus by remember { mutableStateOf(false) }
        val isErrorNewPassword =
            newPasswordState.text.isNotEmpty() &&
            !state.passwordProperties.isPasswordStrong &&
            !state.passwordProperties.isPasswordWeak &&
            !newPasswordHasFocus

        EFPasswordInput(
            state = newPasswordState,
            label = stringResource(R.string.signup_password),
            placeholder = stringResource(R.string.signup_create_password),
            supportingText = "The password doesn't fit the requirements",
            isError = isErrorNewPassword,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Next
            ),
            onKeyboardAction = KeyboardActionHandler {
                focusRequester.requestFocus()
            },
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { newPasswordHasFocus = it.isFocused }
        )
        LaunchedEffect(newPasswordState.text) {
            events.updateNewPassword(newPasswordState.text.toString())
        }

        AnimatedVisibility(
            visible = newPasswordHasFocus,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically(),
        ) {
            PasswordInstructions(state.passwordProperties)
        }

        val passwordConfirmState = rememberTextFieldState()
        var confirmPasswordHasFocus by remember { mutableStateOf(false) }
        val isErrorConfirmPassword =
            passwordConfirmState.text.isNotEmpty() &&
                !state.isConfirmPasswordValid &&
                !confirmPasswordHasFocus

        EFPasswordInput(
            state = passwordConfirmState,
            label = stringResource(R.string.signup_confirm_password),
            placeholder = stringResource(R.string.signup_confirm_password),
            supportingText = stringResource(R.string.signup_the_password_doesn_t_match),
            isError = isErrorConfirmPassword,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
                .focusRequester(focusRequester)
                .onFocusChanged {
                    confirmPasswordHasFocus = it.isFocused
                    if (!it.isFocused && passwordConfirmState.text.isNotEmpty()) {
                        events.validateConfirmPassword()
                    }
                }
        )
        LaunchedEffect(passwordConfirmState.text) {
            events.updateConfirmPassword(passwordConfirmState.text.toString())
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        EFPrimaryButton(
            buttonText = stringResource(R.string.button_continue),
            isEnabled = false,
            onClick = onClickContinue,
        )
    }
}
