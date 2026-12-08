package com.andersenlab.easyfin.authorization.presentation.setpassword.ui.compose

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpContinueButton
import com.andersenlab.easyfin.authorization.presentation.setpassword.SetPasswordViewModel
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.OnConfirmPasswordUpdated
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.OnPasswordSet
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.OnPasswordUpdated
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.SendPassword
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.SetPasswordState
import com.andersenlab.easyfin.reset_password.presentation.PasswordInstructions
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.inputs.EFPasswordInput
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite

@Composable
internal fun PasswordScreen(
    onClickBack: () -> Unit,
    onContinue: () -> Unit
) {

    val viewModel: SetPasswordViewModel = hiltViewModel()
    val state = viewModel.state.collectAsState()

    SetPasswordContent(
        state = state.value,
        onPasswordUpdated = { password -> viewModel.handleEvent(OnPasswordUpdated(password)) },
        onConfirmPasswordUpdated = { password -> viewModel.handleEvent(OnConfirmPasswordUpdated(password)) },
        onPasswordSet = { viewModel.handleEvent(OnPasswordSet) },
        onSendNewPassword = { viewModel.handleEvent(SendPassword) },
        onContinue = onContinue,
        onClickBack = onClickBack,
    )
}

@Composable
private fun SetPasswordContent(
    state: SetPasswordState,
    onPasswordUpdated: (String) -> Unit,
    onConfirmPasswordUpdated: (String) -> Unit,
    onPasswordSet: () -> Unit,
    onSendNewPassword: () -> Unit,
    onContinue: () -> Unit,
    onClickBack: () -> Unit,
) {

    val passwordState = rememberTextFieldState(state.password)
    val confirmPasswordState = rememberTextFieldState(state.confirmPassword)
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }
    var passwordHasFocus by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = neutralWhite
    ) {

        Column(modifier = Modifier.fillMaxSize()) {
            EFBackButton(
                onClick = onClickBack,
                modifier = Modifier.padding(top = 8.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 24.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        focusManager.clearFocus()
                    }
            ) {

                Text(
                    text = stringResource(R.string.password_screen_header),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                Text(
                    text = stringResource(R.string.password_screen_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                EFPasswordInput(
                    state = passwordState,
                    label = stringResource(R.string.password_screen_password),
                    placeholder = stringResource(R.string.password_screen_create_password),
                    isEnabled = true,
                    isError = state.isInputPasswordValid.not() && passwordState.text.isNotEmpty(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        .onFocusChanged {
                            passwordHasFocus = it.isFocused
                        }
                )

                LaunchedEffect(passwordState.text) {
                    onPasswordUpdated(passwordState.text.toString())
                }

                AnimatedVisibility(
                    visible = passwordHasFocus,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically(),
                ) {
                    Column(
                        modifier = Modifier.padding(bottom = 8.dp)
                    ) {
                        PasswordInstructions(state.passwordRequirements)
                    }
                }

                EFPasswordInput(
                    state = confirmPasswordState,
                    label = stringResource(R.string.password_screen_confirm_password),
                    placeholder = stringResource(R.string.password_screen_confirm_password),
                    supportingText = stringResource(R.string.the_password_doesn_t_match),
                    isEnabled = true,
                    isError = state.isConfirmPassword.not(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester)
                        .onFocusChanged {
                        }
                )

                LaunchedEffect(confirmPasswordState.text) {
                    onConfirmPasswordUpdated(confirmPasswordState.text.toString())
                }

                Spacer(modifier = Modifier.weight(1f))
                SignUpContinueButton(
                    modifier = Modifier.padding(bottom = 24.dp),
                    onClick = {
                        onSendNewPassword()
                        onPasswordSet()
                    },
                    isEnabled = state.isActiveButton
                )
            }
        }

        LaunchedEffect(state.isAbleToContinue) {
            if (state.isAbleToContinue) {
                onContinue()
            }
        }
    }
}

@Preview
@Composable
fun PreviewPasswordScreen() {
    SetPasswordContent(
        state = SetPasswordState(),
        onPasswordUpdated = { },
        onConfirmPasswordUpdated = { },
        onPasswordSet = { },
        onSendNewPassword = { },
        onContinue = { },
        onClickBack = { },
    )
}
