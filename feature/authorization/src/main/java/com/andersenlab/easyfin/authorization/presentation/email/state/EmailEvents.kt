package com.andersenlab.easyfin.authorization.presentation.email.state

interface EmailEvents {
    fun onEmailUpdated(email: String)
    fun onCheck(onContinue: () -> Unit)
    fun onCloseNotification()
    fun onCloseServerNotification()
    fun onCloseSignUpNotification()
}
