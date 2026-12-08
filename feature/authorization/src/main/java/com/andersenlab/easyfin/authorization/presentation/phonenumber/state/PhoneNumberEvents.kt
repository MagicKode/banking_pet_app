package com.andersenlab.easyfin.authorization.presentation.phonenumber.state

interface PhoneNumberEvents {
    fun onPhoneNumberChanged(phoneNumber: String)
    fun onCheck(onContinue: () -> Unit)
    fun onCloseNotification()
}
