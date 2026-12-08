package com.andersenlab.easyfin.authorization.presentation.setpasscode.repeatpasscode

import com.andersenlab.easyfin.core.domain.model.LoadingState

internal data class RepeatPasscodeState(
    val passcode: String = "",
    val passcodeSize: Int = 6,
    val arePasscodesDifferent: Boolean = true,
    val isContinueButtonEnabled: Boolean = false,
    val loadingState: LoadingState = LoadingState.OnSuccess,
)
