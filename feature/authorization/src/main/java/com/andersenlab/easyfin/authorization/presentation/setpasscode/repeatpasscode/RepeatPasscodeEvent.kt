package com.andersenlab.easyfin.authorization.presentation.setpasscode.repeatpasscode

internal sealed interface RepeatPasscodeEvent {
    data object OnNavigateBackButton : RepeatPasscodeEvent
    data class OnSecondPasscodeInsertion(val passcode: String) : RepeatPasscodeEvent
    data object OnContinueButton : RepeatPasscodeEvent
    data object OnDismissErrorDialog : RepeatPasscodeEvent
}
