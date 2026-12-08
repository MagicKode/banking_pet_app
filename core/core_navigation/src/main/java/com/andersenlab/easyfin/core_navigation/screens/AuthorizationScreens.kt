package com.andersenlab.easyfin.core_navigation.screens

import kotlinx.serialization.Serializable

object AuthorizationScreens {
    @Serializable
    data object Login

    @Serializable
    data object ResetPassword

    @Serializable
    data class SignUp(val startDestination: String? = null, val email: String? = null)

    @Serializable
    data object SignUpGraph

    @Serializable
    data object Camera

    @Serializable
    data object FirstEntrance

    @Serializable
    data object UserInformation

    @Serializable
    data object ResidentialAddress

    @Serializable
    data object IDInformation

    @Serializable
    data object PhoneNumber

    @Serializable
    data object Email

    @Serializable
    data object Password

    @Serializable
    data object PrivacyPolicy

    @Serializable
    data object FirstPasscode

    @Serializable
    data class RepeatPasscode(val firstPasscode: String)

    @Serializable
    data object SuccessSignUp
}
