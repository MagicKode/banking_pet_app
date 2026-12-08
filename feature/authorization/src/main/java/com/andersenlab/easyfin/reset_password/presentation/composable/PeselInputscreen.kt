package com.andersenlab.easyfin.reset_password.presentation.composable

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.andersenlab.easyfin.reset_password.presentation.state.ResetPasswordState
import com.andersenlab.easyfin.reset_password.presentation.viewmodel.ResetPasswordViewModel
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpContinueButton
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.inputs.EFStandardInput

@Composable
fun PeselScreen(
    viewModel: ResetPasswordViewModel,
    onContinue: () -> Unit,
) {
    val state = viewModel.state.collectAsState()
    PeselScreenContent(
        state.value,
        onPeselUpdated = { newPesel -> viewModel.onPeselUpdated(newPesel) },
        onRequestOTP = { viewModel.requestOtp() },
        onContinue = onContinue
    )
}

@Composable
fun PeselScreenContent(
    state: ResetPasswordState,
    onPeselUpdated: (String) -> Unit,
    onRequestOTP: () -> Unit,
    onContinue: () -> Unit,
) {
    val peselState = rememberTextFieldState(state.pesel)
    val focusManager = LocalFocusManager.current
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(peselState.text) {
        onPeselUpdated(peselState.text.toString())
    }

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
            text = stringResource(R.string.signup_please_enter_your_pesel_number),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        EFStandardInput(
            state = peselState,
            label = stringResource(R.string.authorization_pesel_number),
            placeholder = stringResource(R.string.authorization_enter_pesel_number),
            supportingText = stringResource(state.peselError),
            isEnabled = true,
            isError = !state.isPeselValid,
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
        )

        Spacer(modifier = Modifier.weight(1f))
        SignUpContinueButton(
            onClick = {
                onRequestOTP()
                onContinue()
            },
            isEnabled = state.isPeselValid && peselState.text.isNotEmpty()
        )
    }
}

@Preview
@Composable
fun PreviewPeselInputScreen() {
    PeselScreenContent(
        state = ResetPasswordState(),
        onPeselUpdated = { },
        onRequestOTP = { },
        onContinue = { },
    )
}
