package com.andersenlab.easyfin.authorization.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.data.event.LogInViewModelEvents
import com.andersenlab.easyfin.authorization.domain.usecase.GetRemainingLockTimeUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.GetUserRemoteUseCase
import com.andersenlab.easyfin.authorization.presentation.state.SignUpState
import com.andersenlab.easyfin.core.di.qualifier.PasswordQualifier
import com.andersenlab.easyfin.core.domain.SessionManager
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.presentation.validators.PeselValidatorImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LogInViewModel @Inject constructor(
    private val getUserRemoteUseCase: GetUserRemoteUseCase,
    private val getRemainingLockTimeUseCase: GetRemainingLockTimeUseCase,
    @PasswordQualifier private val passwordRegex: Regex,
    private val sessionManager: SessionManager
) : ViewModel(), LogInViewModelEvents {

    private val _state = MutableStateFlow(SignUpState())
    val state: StateFlow<SignUpState> = _state

    private fun updatePesel(newPesel: String) {
        _state.update {
            it.copy(user = state.value.user.copy(pesel = newPesel))
        }
    }

    private fun updatePassword(newPassword: String) {
        _state.update {
            it.copy(user = state.value.user.copy(password = newPassword))
        }
    }

    private fun validatePesel() {
        val peselValidator = PeselValidatorImpl()
        val isValid = peselValidator.isValid(state.value.user.pesel)

        _state.update {
            val validation = peselValidator(state.value.user.pesel, isValid)

            it.copy(
                isInputPeselValid = validation.first,
                errorText = if (validation.first) R.string.empty_string else validation.second
            )
        }
    }

    private fun validatePassword() {
        val password = state.value.user.password
        val validation = passwordValidator(password)

        _state.update {
            it.copy(
                isInputPasswordValid = validation.first,
                errorText = validation.second
            )
        }
    }

    private fun passwordValidator(password: String): Pair<Boolean, Int> {
        return when {
            password.isEmpty() -> true to state.value.errorText
            password.length !in 8..22 -> false to R.string.authorization_incorrect_password_length
            !passwordRegex.matches(password) -> false to R.string.authorization_incorrect_password_contains
            else -> true to state.value.errorText
        }
    }

    private fun peselValidator(pesel: String, isValid: Boolean): Pair<Boolean, Int> {
        return when {
            pesel.isEmpty() -> true to R.string.empty_string
            !isValid -> false to R.string.pesel_error_improper_format
            else -> true to R.string.empty_string
        }
    }

    private fun validateButton() {
        val isValid = state.value.isInputPeselValid && state.value.isInputPasswordValid &&
            state.value.user.pesel.isNotEmpty() && state.value.user.password.isNotEmpty() &&
            state.value.isLogInLock.not()

        _state.update {
            it.copy(isActiveButton = isValid)
        }
    }

    private suspend fun validateLogIn() {
        when (val response = getUserRemoteUseCase.invoke(state.value.user.pesel, state.value.user.password)) {
            is Result.Success -> {
                _state.update {
                    it.copy(
                        user = response.data.user,
                        isLogInDataValid = true,
                        isShowLogInNotification = false,
                        logInAttempt = 0
                    )
                }
                sessionManager.startSession(response.data.accessToken)
            }

            is Result.Error -> {
                _state.update {
                    it.copy(
                        isLogInDataValid = false,
                        logInAttempt = it.logInAttempt + 1
                    )
                }
                checkLoginAttempt()
            }
        }
    }

    private fun checkLoginAttempt() {
        if (state.value.logInAttempt == LOGIN_ATTEMPT_COUNT) {
            checkIsLogInLock(true)
        } else {
            _state.update {
                it.copy(
                    isShowLogInNotification = true,
                )
            }
        }
    }

    override fun onPeselUpdated(newPesel: String) {
        updatePesel(newPesel)
        validatePesel()
        validateButton()
    }

    override fun onPasswordUpdated(newPassword: String) {
        updatePassword(newPassword)
        validatePassword()
        validateButton()
    }

    override fun closeLogInNotification() {
        _state.update {
            it.copy(isShowLogInNotification = false)
        }
    }

    override fun closeLogInLockNotification(isFirstTime: Boolean) {
        _state.update {
            if (isFirstTime) {
                it.copy(isSnowFirstLogInLockNotification = false)
            } else {
                it.copy(isSnowSecondLogInLockNotification = false)
            }
        }
    }

    private suspend fun getRemainingLockTime() {
        when (val remainingLockTime = getRemainingLockTimeUseCase.invoke(state.value.user.pesel)) {
            is Result.Success -> {
                if (remainingLockTime.data.isBlocked) {
                    val remainingTime = remainingLockTime.data.blockingTimeRemainingSeconds
                    _state.update {
                        it.copy(
                            lockTimer = remainingTime,
                            formattedLockTimer = formatTime(remainingTime),
                            isLogInLock = true
                        )
                    }
                }
            }

            is Result.Error -> {
                _state.update {
                    it.copy(lockTimer = 0, isLogInLock = false)
                }
            }
        }
    }

    private suspend fun startLockTimer() {
        while (state.value.lockTimer > 0) {
            delay(START_LOCK_TIME)
            val newTime = state.value.lockTimer - 1
            _state.update {
                it.copy(
                    lockTimer = newTime,
                    formattedLockTimer = formatTime(newTime)
                )
            }
        }

        _state.update {
            it.copy(isLogInLock = false)
        }
    }

    override fun checkIsLogInLock(isFirstTime: Boolean) {
        viewModelScope.launch {
            getRemainingLockTime()

            if (state.value.isLogInLock.not()) {
                validateLogIn()
            } else {
                showLockNotification(isFirstTime)
                startLockTimer()
            }
        }
    }

    private fun showLockNotification(isFirstTime: Boolean) {
        _state.update {
            if (isFirstTime) {
                it.copy(
                    isSnowFirstLogInLockNotification = true,
                )
            } else {
                it.copy(isSnowSecondLogInLockNotification = true)
            }
        }
    }

    private fun formatTime(seconds: Int): String {
        val minutes = seconds / 60
        val secs = seconds % 60
        return String.format("%02d:%02d", minutes, secs)
    }

    companion object {
        const val LOGIN_ATTEMPT_COUNT = 3
        const val START_LOCK_TIME = 1000L
    }
}
