package com.andersenlab.easyfin.reset_password.presentation.composable

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.PhotoUploadedDialog
import com.andersenlab.easyfin.reset_password.presentation.PasswordInstructions
import com.andersenlab.easyfin.reset_password.presentation.state.ResetPasswordState
import com.andersenlab.easyfin.reset_password.presentation.viewmodel.ResetPasswordViewModel
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpContinueButton
import com.andersenlab.easyfin.uikit.inputs.EFPasswordInput

@Composable
fun NewPasswordScreen(
    viewModel: ResetPasswordViewModel,
    onContinue: () -> Unit,
) {
    val state = viewModel.state.collectAsState()
    NewPasswordContent(
        state = state.value,
        onNewPasswordUpdated = { newPassword -> viewModel.onNewPasswordUpdated(newPassword) },
        onConfirmNewPasswordUpdated = { newPassword -> viewModel.onConfirmNewPasswordUpdated(newPassword) },
        onPasswordReset = { viewModel.onPasswordReset() },
        onSendNewPassword = { viewModel.sendNewPassword() },
        onContinue = onContinue
    )
}

@Composable
fun NewPasswordContent(
    state: ResetPasswordState,
    onNewPasswordUpdated: (String) -> Unit,
    onConfirmNewPasswordUpdated: (String) -> Unit,
    onPasswordReset: () -> Unit,
    onSendNewPassword: () -> Unit,
    onContinue: () -> Unit,
) {
    val newPasswordState = rememberTextFieldState(state.newPassword)
    val confirmNewPasswordState = rememberTextFieldState(state.confirmNewPassword)
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }
    var passwordHasFocus by remember { mutableStateOf(false) }
    var isOldPassword by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                focusManager.clearFocus()
            }
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Text(
            text = stringResource(R.string.reset_a_password),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Text(
            text = stringResource(R.string.please_create_a_new_password),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        EFPasswordInput(
            state = newPasswordState,
            label = stringResource(R.string.new_password),
            placeholder = stringResource(R.string.enter_new_password),
            supportingText = if (isOldPassword) stringResource(R.string.you_ve_used_your_old_password) else "",
            isEnabled = true,
            isError = !state.isNewPasswordValid && newPasswordState.text.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged {
                    passwordHasFocus = it.isFocused
                }
        )
        LaunchedEffect(newPasswordState.text) {
            onNewPasswordUpdated(newPasswordState.text.toString())
        }

        AnimatedVisibility(
            visible = passwordHasFocus,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically(),
        ) {
            PasswordInstructions(state.passwordRequirements)
        }

        EFPasswordInput(
            state = confirmNewPasswordState,
            label = stringResource(R.string.confirm_new_password),
            placeholder = stringResource(R.string.confirm_new_password),
            supportingText = stringResource(R.string.the_password_doesn_t_match),
            isEnabled = true,
            isError = !state.isConfirmNewPassword,
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged {
                }
        )

        LaunchedEffect(confirmNewPasswordState.text) {
            onConfirmNewPasswordUpdated(confirmNewPasswordState.text.toString())
        }

        Spacer(modifier = Modifier.weight(1f))
        SignUpContinueButton(
            onClick = {
                onSendNewPassword()
                onPasswordReset()
            },
            isEnabled = state.isActiveButton
        )
    }

    // todo replace with a general reusable dialog
    if (state.isPasswordReset) {
        PhotoUploadedDialog(
            titleText = stringResource(R.string.password_has_been_changed),
            bodyText = stringResource(R.string.the_password_is_successfully_changed),
            buttonText = stringResource(R.string.password_ok),
            onCloseDialog = {
                onContinue()
            }
        )
    }
}

@Preview
@Composable
fun PreviewNewPasswordScreen() {
    NewPasswordContent(
        state = ResetPasswordState(),
        onNewPasswordUpdated = { },
        onConfirmNewPasswordUpdated = { },
        onPasswordReset = { },
        onSendNewPassword = { },
        onContinue = { }
    )
}
