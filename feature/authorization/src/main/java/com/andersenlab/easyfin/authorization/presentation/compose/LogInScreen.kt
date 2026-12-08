package com.andersenlab.easyfin.authorization.presentation.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.state.SignUpState
import com.andersenlab.easyfin.authorization.presentation.viewmodel.LogInViewModel
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.inputs.EFPasswordInput
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.buttonRegularTextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle

@Composable
internal fun LogInScreen(
    onReset: () -> Unit,
    navigateToMainPage: () -> Unit,
    onBackToWelcome: () -> Unit
) {
    val viewModel: LogInViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LogInScreenContent(
        state = state,
        onPeselUpdated = { pesel -> viewModel.onPeselUpdated(pesel) },
        onPasswordUpdated = { password -> viewModel.onPasswordUpdated(password) },
        checkIsLogInLock = { viewModel.checkIsLogInLock(false) },
        closeLogInNotification = { viewModel.closeLogInNotification() },
        closeLogInLockNotification = { isFirstTime -> viewModel.closeLogInLockNotification(isFirstTime) },
        onReset = onReset,
        navigateToMainPage = navigateToMainPage,
        onBackToWelcome = onBackToWelcome
    )
}

@Composable
private fun LogInScreenContent(
    state: SignUpState,
    onPeselUpdated: (String) -> Unit,
    onPasswordUpdated: (String) -> Unit,
    checkIsLogInLock: () -> Unit,
    closeLogInNotification: () -> Unit,
    closeLogInLockNotification: (Boolean) -> Unit,
    onReset: () -> Unit,
    navigateToMainPage: () -> Unit,
    onBackToWelcome: () -> Unit
) {
    val context = LocalContext.current
    val peselState = rememberTextFieldState()
    val passwordState = rememberTextFieldState()

    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(neutralWhite)
    ) {
        EFBackButton(
            onClick = { onBackToWelcome() }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(neutralWhite)
                .padding(16.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { focusManager.clearFocus() }
        ) {
            Text(
                text = stringResource(id = R.string.authorization_welcome),
                style = h3HeadlineMediumTextStyle,
                color = neutralBlack
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(id = R.string.authorization_welcome_details),
                style = body1TextStyle,
                color = neutralBlack
            )

            Spacer(modifier = Modifier.height(24.dp))

            EFStandardInput(
                state = peselState,
                label = stringResource(id = R.string.authorization_pesel_number),
                placeholder = stringResource(id = R.string.authorization_enter_pesel_number),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                onKeyboardAction = {
                    focusRequester.requestFocus()
                },
                supportingText = stringResource(state.errorText),
                isEnabled = state.isLogInLock.not(),
                isError = state.isInputPeselValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )

            LaunchedEffect(peselState.text) {
                onPeselUpdated(peselState.text.toString())
            }

            Spacer(modifier = Modifier.height(16.dp))

            EFPasswordInput(
                state = passwordState,
                label = stringResource(id = R.string.authorization_password),
                placeholder = stringResource(id = R.string.authorization_enter_password),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                onKeyboardAction = {
                    focusManager.clearFocus()
                },
                supportingText = stringResource(state.errorText),
                isEnabled = state.isLogInLock.not(),
                isError = state.isInputPasswordValid.not(),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )

            LaunchedEffect(passwordState.text) {
                onPasswordUpdated(passwordState.text.toString())
            }
            Spacer(modifier = Modifier.height(12.dp))

            TextButton(
                onClick = onReset,
                contentPadding = PaddingValues(0.dp),
            ) {
                Text(
                    stringResource(id = R.string.authorization_forgot_password),
                    style = buttonRegularTextStyle,
                    color = systemLink,
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            if (state.isLogInLock) {
                ScreenLock(context, state.formattedLockTimer)
            }

            EFPrimaryButton(
                buttonText = stringResource(id = R.string.authorization_log_in),
                isEnabled = state.isActiveButton,
                onClick = {
                    if (state.isActiveButton) {
                        checkIsLogInLock()
                    }
                }
            )
        }
    }

    LaunchedEffect(state.isLogInDataValid) {
        if (state.isLogInDataValid) {
            navigateToMainPage()
        }
    }

    if (state.isShowLogInNotification) {
        EFNotificationDialog(
            titleText = context.getString(R.string.authorization_notification_title),
            bodyText = context.getString(R.string.authorization_notification_body),
            buttonText = context.getString(R.string.authorization_notification_ok),
            onCloseDialog = {
                closeLogInNotification()
            }
        )
    }

    if (state.isSnowFirstLogInLockNotification) {
        EFNotificationDialog(
            titleText = context.getString(R.string.authorization_notification_title),
            bodyText = context.getString(R.string.authorization_first_lock_notification_body),
            buttonText = context.getString(R.string.authorization_notification_ok),
            onCloseDialog = {
                closeLogInLockNotification(true)
            }
        )
    }

    if (state.isSnowSecondLogInLockNotification) {
        EFNotificationDialog(
            bodyText = context.getString(R.string.authorization_after_lock_notification_body),
            buttonText = context.getString(R.string.authorization_notification_ok),
            onCloseDialog = {
                closeLogInLockNotification(false)
            }
        )
    }
}

@Preview
@Composable
private fun Preview() {
    LogInScreenContent(
        state = SignUpState(),
        onPeselUpdated = { },
        onPasswordUpdated = { },
        checkIsLogInLock = { },
        closeLogInNotification = { },
        closeLogInLockNotification = { },
        onReset = { },
        navigateToMainPage = {},
        onBackToWelcome = {}
    )
}
