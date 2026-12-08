package com.andersenlab.easyfin.authorization.presentation.setpasscode.firstpasscode

internal sealed interface FirstPasscodeEvent {
    data object OnNavigateBackButton : FirstPasscodeEvent
    data class OnFirstPasscodeInsertion(val passcode: String) : FirstPasscodeEvent
    data class OnContinueButton(val passcode: String) : FirstPasscodeEvent
}
