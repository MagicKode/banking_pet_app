package com.andersenlab.easyfin.authorization.presentation.firstlogin.states

import com.andersenlab.easyfin.authorization.presentation.firstlogin.routes.FirstLoginNavRoutes
import com.andersenlab.easyfin.core.presentation.validators.PasswordRequirements

data class FirstLogInScreensState(
    val newPasswordState: String = "",
    val confirmPasswordState: String = "",
    val passwordProperties: PasswordRequirements = PasswordRequirements(),
    val isConfirmPasswordValid: Boolean = true,
    val startScreen: String = FirstLoginNavRoutes.FIRST_ENTRANCE.name
)
