package com.andersenlab.easyfin.authorization.presentation.setpasscode.firstpasscode

internal sealed interface FirstPasscodeEffect {
    data object NavigateBack : FirstPasscodeEffect
    data class NavigateToRepeatPasscode(val firstPasscode: String) : FirstPasscodeEffect
}
