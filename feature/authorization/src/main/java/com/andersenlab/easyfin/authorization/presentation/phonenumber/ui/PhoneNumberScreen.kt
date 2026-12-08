package com.andersenlab.easyfin.authorization.presentation.phonenumber.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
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
import com.andersenlab.easyfin.authorization.presentation.phonenumber.PhoneNumberViewModel
import com.andersenlab.easyfin.authorization.presentation.phonenumber.state.PhoneNumberState
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.inputs.EFPhoneInput
import com.andersenlab.easyfin.uikit.systemelements.EFNotificationDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite

@Composable
internal fun PhoneNumberScreen(
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
) {
    val viewModel: PhoneNumberViewModel = hiltViewModel()

    val state = viewModel.state.collectAsState()
    PhoneNumberScreenContent(
        state = state.value,
        onPhoneNumberChanged = { newPhoneNumber -> viewModel.onPhoneNumberChanged(newPhoneNumber) },
        onClickBack = onClickBack,
        onContinue = onContinue,
        onCheck = { value -> viewModel.onCheck(value) },
        onCloseNotification = { viewModel.onCloseNotification() },
    )
}

@Composable
private fun PhoneNumberScreenContent(
    state: PhoneNumberState,
    onPhoneNumberChanged: (newPhoneNumber: String) -> Unit,
    onCheck: (() -> Unit) -> Unit,
    onCloseNotification: () -> Unit,
    onClickBack: () -> Unit,
    onContinue: () -> Unit,
) {
    val phoneNumberState = rememberTextFieldState(state.phoneNumber)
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
                verticalArrangement = Arrangement.SpaceEvenly,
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
                    text = stringResource(R.string.sign_up_phone_number),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                EFPhoneInput(
                    state = phoneNumberState,
                    label = stringResource(R.string.sign_up_phone_number),
                    placeholder = stringResource(R.string.sign_up_enter_phone_number),
                    supportingText = stringResource(R.string.sign_up_error_phone_number),
                    isEnabled = true,
                    isError = state.isPhoneNumberValid.not(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                )

                LaunchedEffect(phoneNumberState.text) {
                    onPhoneNumberChanged(phoneNumberState.text.toString())
                }

                Spacer(modifier = Modifier.weight(1f))
                SignUpContinueButton(
                    onClick = { onCheck(onContinue) },
                    isEnabled = state.isActiveButton
                )
            }
        }
    }

    if (state.isShowPhoneNotification) {
        EFNotificationDialog(
            titleText = stringResource(R.string.pesel_validationnotification_title),
            bodyText = stringResource(R.string.phone_validation_notification_body),
            buttonText = stringResource(R.string.authorization_notification_ok),
        ) {
            onCloseNotification()
        }
    }
}

@Preview
@Composable
private fun PreviewPhoneNumberScreenContent() {
    PhoneNumberScreenContent(
        state = PhoneNumberState(),
        onPhoneNumberChanged = { },
        onClickBack = { },
        onContinue = { },
        onCheck = { },
        onCloseNotification = { },
    )
}
