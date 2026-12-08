package com.andersenlab.easyfin.authorization.presentation.setpasscode.firstpasscode

import BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class FirstPasscodeViewModel @Inject constructor() :
    BaseViewModel<FirstPasscodeState, FirstPasscodeEvent, FirstPasscodeEffect>() {

    override fun produceInitialState() = FirstPasscodeState()

    override fun handleEvent(event: FirstPasscodeEvent, state: FirstPasscodeState) {
        when (event) {
            is FirstPasscodeEvent.OnFirstPasscodeInsertion -> onPasscodeInsertion(event = event)

            is FirstPasscodeEvent.OnContinueButton -> sendEffect(
                FirstPasscodeEffect.NavigateToRepeatPasscode(firstPasscode = uiState.value.passcode)
            )

            is FirstPasscodeEvent.OnNavigateBackButton -> sendEffect(FirstPasscodeEffect.NavigateBack)
        }
    }

    private fun onPasscodeInsertion(event: FirstPasscodeEvent.OnFirstPasscodeInsertion) {
        setState {
            copy(
                isContinueButtonEnabled = event.passcode.length == uiState.value.passcodeSize,
                passcode = event.passcode,
            )
        }
    }
}
