package com.andersenlab.easyfin.reset_password.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.domain.usecase.RequestOtpUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.SendNewPasswordUseCase
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.presentation.validators.PasswordValidator
import com.andersenlab.easyfin.core.presentation.validators.PeselValidatorImpl
import com.andersenlab.easyfin.reset_password.presentation.event.ResetPasswordViewModelEvents
import com.andersenlab.easyfin.reset_password.presentation.state.ResetPasswordState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class ResetPasswordViewModel @Inject constructor(
    private val requestOtpUseCase: RequestOtpUseCase,
    private val sendNewPasswordUseCase: SendNewPasswordUseCase,
) : ViewModel(), ResetPasswordViewModelEvents {

    private val _state = MutableStateFlow(ResetPasswordState())
    val state: StateFlow<ResetPasswordState> = _state

    private val navMessagesChannel = Channel<String>()
    val navMessages = navMessagesChannel.receiveAsFlow()

    fun navigateToRoute(navRoute: String) {
        viewModelScope.launch {
            navMessagesChannel.send(navRoute)
        }
    }

    private fun updatePesel(newPesel: String) {
        _state.update {
            it.copy(pesel = newPesel)
        }
    }

    private fun validatePesel() {
        val peselValidator = PeselValidatorImpl()
        val isValid = peselValidator.isValid(state.value.pesel)

        _state.update { currentState ->
            val validation = peselValidator(state.value.pesel, isValid)

            currentState.copy(
                isPeselValid = validation.first,
                peselError = if (validation.first) R.string.empty_string else validation.second
            )
        }
    }

    override fun onPeselUpdated(newPesel: String) {
        updatePesel(newPesel)
        validatePesel()
    }

    private fun updateNewPassword(newPassword: String) {
        _state.update { currentState ->
            currentState.copy(newPassword = newPassword)
        }
    }

    private fun validateNewPassword() {
        val passwordStrength = PasswordValidator().isValid(state.value.newPassword)

        _state.update { currentState ->
            val isValid = passwordStrength.isPasswordWeak || passwordStrength.isPasswordStrong
            currentState.copy(
                isNewPasswordValid = isValid,
                passwordRequirements = passwordStrength
            )
        }
    }

    private fun peselValidator(pesel: String, isValid: Boolean): Pair<Boolean, Int> {
        return when {
            pesel.isEmpty() -> true to R.string.empty_string
            !isValid -> false to R.string.pesel_error_improper_format
            else -> true to R.string.empty_string
        }
    }

    override fun onNewPasswordUpdated(newPassword: String) {
        updateNewPassword(newPassword)
        validateNewPassword()
        validateButton()
    }

    private fun updateConfirmNewPassword(confirmPassword: String) {
        _state.update { currentState ->
            currentState.copy(confirmNewPassword = confirmPassword)
        }
    }

    private fun validateConfirmNewPassword() {
        val isValid = state.value.newPassword == state.value.confirmNewPassword
        _state.update { currentState ->
            currentState.copy(isConfirmNewPassword = isValid)
        }
    }

    override fun onConfirmNewPasswordUpdated(newPassword: String) {
        updateConfirmNewPassword(newPassword)
        validateConfirmNewPassword()
        validateButton()
    }

    override fun onPasswordReset() {
        val isValid = state.value.isNewPasswordValid && state.value.isConfirmNewPassword
        _state.update { currentState ->
            currentState.copy(isPasswordReset = isValid)
        }
    }

    override fun onOtpStateUpdate(otp: String) {
        _state.update { currentState ->
            currentState.copy(otpState = otp)
        }
    }

    private fun validateButton() {
        val isValid = state.value.newPassword.isNotEmpty() &&
            state.value.confirmNewPassword.isNotEmpty() &&
            state.value.isNewPasswordValid && state.value.isConfirmNewPassword
        _state.update {
            it.copy(isActiveButton = isValid)
        }
    }

    override fun requestOtp() {
        viewModelScope.launch {
            when (requestOtpUseCase(state.value.pesel)) {
                is Result.Success -> Timber.d("OTP send successfully")
                is Result.Error -> Timber.d(
                    "OTP send error: Validation failed (invalid PESEL) or password is not yet set"
                )
            }
        }
    }

    override fun sendNewPassword() {
        viewModelScope.launch {
            when (
                val result = sendNewPasswordUseCase.invoke(
                    state.value.pesel,
                    state.value.otpState,
                    state.value.newPassword
                )
            ) {
                is Result.Success -> {
                    Timber.d("Password reset successfully")
                }

                is Result.Error -> {
                    when (result.error) {
                        NetworkError.DATA_NOT_FOUND -> Timber.d("Client or OTP not found")
                        NetworkError.VALIDATION_FAILED -> Timber.d("Validation failed or OTP invalid/expired")
                        else -> Timber.d("Unknown error")
                    }
                }
            }
        }
    }
}
