package com.andersenlab.easyfin.authorization.presentation.setpasscode.repeatpasscode

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.setpasscode.firstpasscode.PasscodeDigitsSection
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.systemelements.NetworkErrorDialog
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
internal fun RepeatPasscodeScreen(
    firstPasscode: String,
    navigateToPreviousScreen: () -> Unit,
    navigateToSuccessSignUpScreen: () -> Unit,
) {
    val viewModel: RepeatPasscodeViewModel = hiltViewModel(
        creationCallback = { factory: RepeatPasscodeViewModel.RepeatPasscodeViewModelFactory ->
            factory.create(firstPasscode)
        }
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            RepeatPasscodeEffect.NavigateBack -> navigateToPreviousScreen()
            RepeatPasscodeEffect.NavigateToSuccessSignUp -> navigateToSuccessSignUpScreen()
        }
    }

    RepeatPasscodeContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@Composable
private fun RepeatPasscodeContent(
    uiState: RepeatPasscodeState,
    eventEmitter: (RepeatPasscodeEvent) -> Unit,
) {

    when (uiState.loadingState) {
        LoadingState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = accentYellowPrimary,
                    trackColor = accentGrayTetriary,
                )
            }
        }
        LoadingState.OnError -> {
            NetworkErrorDialog(
                onCloseDialog = { eventEmitter.invoke(RepeatPasscodeEvent.OnDismissErrorDialog) }
            )
        }
        LoadingState.OnSuccess -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(neutralWhite),
            ) {

                EFBackButton(
                    onClick = { eventEmitter.invoke(RepeatPasscodeEvent.OnNavigateBackButton) },
                    modifier = Modifier.padding(top = 16.dp),
                )
                Column(
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                ) {
                    Text(
                        text = stringResource(R.string.first_passcode_screen_header),
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(vertical = 16.dp),
                    )
                    Text(
                        text = stringResource(R.string.repeat_passcode_screen_body),
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(bottom = 24.dp),
                    )
                    PasscodeDigitsSection(
                        modifier = Modifier.fillMaxWidth(),
                        size = uiState.passcodeSize,
                        isError = uiState.arePasscodesDifferent,
                        supportingText = stringResource(R.string.repeat_passcode_screen_passcode_input_error_text),
                        getPasscode = { passcode ->
                            eventEmitter.invoke(RepeatPasscodeEvent.OnSecondPasscodeInsertion(passcode = passcode))
                        },
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    EFPrimaryButton(
                        buttonText = stringResource(UiKitR.string.common_continue),
                        isEnabled = uiState.isContinueButtonEnabled,
                        onClick = {
                            eventEmitter.invoke(RepeatPasscodeEvent.OnContinueButton)
                        },
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun RepeatPasscodePreview() {
    RepeatPasscodeContent(
        uiState = RepeatPasscodeState(),
        eventEmitter = {},
    )
}
