package com.andersenlab.easyfin.authorization.data.event

interface LogInViewModelEvents {
    fun onPeselUpdated(newPesel: String)
    fun onPasswordUpdated(newPassword: String)

    fun checkIsLogInLock(isFirstTime: Boolean)
    fun closeLogInNotification()
    fun closeLogInLockNotification(isFirstTime: Boolean)
}
