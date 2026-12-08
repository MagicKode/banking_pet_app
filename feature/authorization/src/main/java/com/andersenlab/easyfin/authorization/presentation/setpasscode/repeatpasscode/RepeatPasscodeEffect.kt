package com.andersenlab.easyfin.authorization.presentation.setpasscode.repeatpasscode

internal sealed interface RepeatPasscodeEffect {
    data object NavigateBack : RepeatPasscodeEffect
    data object NavigateToSuccessSignUp : RepeatPasscodeEffect
}
