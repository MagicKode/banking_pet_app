package com.andersenlab.easyfin.authorization.presentation.email.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpContinueButton
import com.andersenlab.easyfin.authorization.presentation.email.EmailViewModel
import com.andersenlab.easyfin.authorization.presentation.email.state.EmailState
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite

@Composable
internal fun EmailScreen(
    onClickBack: () -> Unit,
    onContinue: (String) -> Unit,
) {
    val viewModel: EmailViewModel = hiltViewModel()

    val state = viewModel.state.collectAsState()
    EmailScreenContent(
        state = state.value,
        onEmailUpdated = { newEmail -> viewModel.onEmailUpdated(newEmail) },
        onCheck = { value -> viewModel.onCheck(value) },
        onCloseNotification = { viewModel.onCloseNotification() },
        onCloseServerNotification = { viewModel.onCloseServerNotification() },
        onCloseSignUpNotification = { viewModel.onCloseSignUpNotification() },
        onClickBack = onClickBack,
        onContinue = onContinue,
    )
}

@Composable
private fun EmailScreenContent(
    state: EmailState,
    onEmailUpdated: (email: String) -> Unit,
    onCheck: (() -> Unit) -> Unit,
    onCloseNotification: () -> Unit,
    onCloseSignUpNotification: () -> Unit,
    onCloseServerNotification: () -> Unit,
    onClickBack: () -> Unit,
    onContinue: (String) -> Unit,
) {
    val emailState = rememberTextFieldState(state.email)
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = neutralWhite
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            EFBackButton(
                onClick = onClickBack,
                modifier = Modifier.padding(start = 8.dp, top = 8.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(neutralWhite)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        focusManager.clearFocus()
                    }
                    .padding(horizontal = 24.dp, vertical = 24.dp)
            ) {
                Text(
                    text = stringResource(R.string.sign_up_email),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                Text(
                    text = stringResource(R.string.sign_up_email_description),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                EFStandardInput(
                    state = emailState,
                    label = stringResource(R.string.sign_up_email),
                    placeholder = stringResource(R.string.sign_up_enter_email),
                    supportingText = stringResource(R.string.sign_up_error_email),
                    isEnabled = true,
                    isError = state.isEmailValid.not(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )

                LaunchedEffect(emailState.text) {
                    onEmailUpdated(emailState.text.toString())
                }

                Spacer(modifier = Modifier.weight(1f))
                SignUpContinueButton(
                    onClick = {
                        onCheck { onContinue(state.email) }
                    },
                    isEnabled = state.isActiveButton
                )
            }
        }
    }

    if (state.isShowEmailNotification) {
        EFNotificationDialog(
            titleText = stringResource(R.string.pesel_validationnotification_title),
            bodyText = stringResource(R.string.email_validation_notification_body),
            buttonText = stringResource(R.string.authorization_notification_ok),
        ) {
            onCloseNotification()
        }
    }

    if (state.isShowServerNotification) {
        EFNotificationDialog(
            titleText = stringResource(R.string.pesel_validationnotification_title),
            bodyText = stringResource(R.string.server_notification_body),
            buttonText = stringResource(R.string.authorization_notification_ok),
        ) {
            onCloseServerNotification()
        }
    }

    // TODO replace with real notification when design will be ready
    if (state.isShowSignUpNotification) {
        EFNotificationDialog(
            titleText = stringResource(R.string.email_screen_notification_title),
            bodyText = stringResource(R.string.email_screen_notification_body),
            buttonText = stringResource(R.string.authorization_notification_ok),
        ) {
            onCloseSignUpNotification()
        }
    }
}

@Preview
@Composable
private fun PreviewEmailScreenContent() {
    EmailScreenContent(
        state = EmailState(),
        onEmailUpdated = {},
        onClickBack = {},
        onContinue = {},
        onCheck = { },
        onCloseNotification = { },
        onCloseServerNotification = { },
        onCloseSignUpNotification = { }
    )
}
