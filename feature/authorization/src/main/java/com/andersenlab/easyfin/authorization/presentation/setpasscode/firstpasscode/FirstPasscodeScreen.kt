package com.andersenlab.easyfin.authorization.presentation.setpasscode.firstpasscode

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.inputs.otp.EF_OTP_Element
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemError
import com.andersenlab.easyfin.uikit.theme.helpTextStyle
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
internal fun FirstPasscodeScreen(
    navigateToPreviousScreen: () -> Unit,
    navigateToRepeatPasscodeScreen: (String) -> Unit,
) {
    val viewModel: FirstPasscodeViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            is FirstPasscodeEffect.NavigateBack -> navigateToPreviousScreen()
            is FirstPasscodeEffect.NavigateToRepeatPasscode -> {
                navigateToRepeatPasscodeScreen(effect.firstPasscode)
            }
        }
    }

    FirstPasscodeContent(
        uiState = uiState,
        eventEmitter = viewModel::handleEvent
    )
}

@Composable
private fun FirstPasscodeContent(
    uiState: FirstPasscodeState,
    eventEmitter: (FirstPasscodeEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(neutralWhite)
    ) {
        EFBackButton(
            onClick = { eventEmitter.invoke(FirstPasscodeEvent.OnNavigateBackButton) },
            modifier = Modifier.padding(top = 16.dp)
        )
        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
        ) {

            Text(
                text = stringResource(R.string.first_passcode_screen_header),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            Text(
                text = stringResource(R.string.first_passcode_screen_body),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            PasscodeDigitsSection(
                modifier = Modifier.fillMaxWidth(),
                size = uiState.passcodeSize,
                getPasscode = { passcode ->
                    eventEmitter.invoke(FirstPasscodeEvent.OnFirstPasscodeInsertion(passcode = passcode))
                }
            )
            Spacer(modifier = Modifier.weight(1f))
            EFPrimaryButton(
                buttonText = stringResource(UiKitR.string.common_continue),
                isEnabled = uiState.isContinueButtonEnabled,
                onClick = {
                    eventEmitter.invoke(
                        FirstPasscodeEvent.OnContinueButton(
                            passcode = uiState.passcode
                        )
                    )
                },
            )
        }
    }
}

@Composable
internal fun PasscodeDigitsSection(
    modifier: Modifier = Modifier,
    size: Int,
    isError: Boolean = false,
    supportingText: String = "",
    getPasscode: (String) -> Unit,
) {
    val focusManager = LocalFocusManager.current
    val list = rememberSaveable { MutableList(size) { "" } }

    Box(
        contentAlignment = Center,
        modifier = modifier
    ) {
        Column {
            Row {
                repeat(size) { i ->
                    EF_OTP_Element(
                        borderColor = if (isError) systemError else accentGrayTetriary,
                        onValueChange = { digit ->
                            list[i] = digit

                            val allFilled = list.all { it.isNotEmpty() }

                            when {
                                digit.isEmpty() -> {}
                                i < size - 1 && !allFilled -> focusManager.moveFocus(FocusDirection.Next)
                                i == size - 1 && allFilled -> focusManager.clearFocus()
                            }
                            getPasscode(list.joinToString(""))
                        },
                    )
                }
            }
            if (isError) {
                Text(
                    text = supportingText,
                    style = helpTextStyle,
                    color = systemError,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }
    }
}

@Preview
@Composable
private fun PasscodeScreenPreview() {
    FirstPasscodeContent(
        uiState = FirstPasscodeState(),
        eventEmitter = {},
    )
}
