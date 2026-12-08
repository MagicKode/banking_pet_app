package com.andersenlab.easyfin.authorization.data.event

interface SignUpViewModelEvents {

    fun onFirstNameUpdated(name: String)
    fun onMiddleNameUpdated(middleName: String)
    fun onLastNameUpdated(lastName: String)
    fun onDateOfBirthUpdated(dateOfBirth: String)
    fun onPeselUpdated(pesel: String)
    fun onPrivacyUpdated()

    fun checkPesel(onContinue: () -> Unit)
    fun closePeselValidationErrorNotification()
    fun closeUserPeselRegisteredNotification()
}
