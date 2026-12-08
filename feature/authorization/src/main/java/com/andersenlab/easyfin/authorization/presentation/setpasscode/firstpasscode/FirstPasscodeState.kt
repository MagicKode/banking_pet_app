package com.andersenlab.easyfin.authorization.presentation.setpasscode.firstpasscode

internal data class FirstPasscodeState(
    val passcode: String = "",
    val isContinueButtonEnabled: Boolean = false,
    val passcodeSize: Int = 6,
)
