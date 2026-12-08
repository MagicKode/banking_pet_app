package com.andersenlab.easyfin.authorization.presentation.setpassword.state

typealias OnPasswordUpdated = SetPasswordEvent.OnPasswordUpdated
typealias OnConfirmPasswordUpdated = SetPasswordEvent.OnConfirmPasswordUpdated
typealias OnPasswordSet = SetPasswordEvent.OnPasswordSet
typealias SendPassword = SetPasswordEvent.SendPassword

sealed class SetPasswordEvent {
    data class OnPasswordUpdated(val password: String) : SetPasswordEvent()
    data class OnConfirmPasswordUpdated(val password: String) : SetPasswordEvent()
    data object OnPasswordSet : SetPasswordEvent()
    data object SendPassword : SetPasswordEvent()
}
