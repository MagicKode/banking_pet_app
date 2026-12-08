package com.andersenlab.easyfin.authorization.presentation.firstlogin.events

interface FirstLogInViewModelEvents {
    fun updateNewPassword(newPassword: String)
    fun updateConfirmPassword(newPassword: String)
    fun validateConfirmPassword()

    fun navigateToRoute(route: String)
}
