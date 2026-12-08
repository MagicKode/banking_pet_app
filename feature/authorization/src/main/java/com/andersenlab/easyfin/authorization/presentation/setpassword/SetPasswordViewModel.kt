package com.andersenlab.easyfin.authorization.presentation.setpassword

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.domain.usecase.ClearSessionUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.SetPasswordUseCase
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.OnConfirmPasswordUpdated
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.OnPasswordSet
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.OnPasswordUpdated
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.SendPassword
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.SetPasswordEvent
import com.andersenlab.easyfin.authorization.presentation.setpassword.state.SetPasswordState
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import com.andersenlab.easyfin.core.presentation.validators.PasswordValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class SetPasswordViewModel @Inject constructor(
    private val setPasswordUseCase: SetPasswordUseCase,
    private val registrationSessionRepository: RegistrationSessionRepository,
    private val clearSessionUseCase: ClearSessionUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(SetPasswordState())
    val state: StateFlow<SetPasswordState> = _state

    fun handleEvent(event: SetPasswordEvent) {
        when (event) {

            is OnPasswordUpdated -> {
                updateState(password = event.password)
            }

            is OnConfirmPasswordUpdated -> {
                updateState(confirmPassword = event.password)
            }

            is OnPasswordSet -> onPasswordSet()

            is SendPassword -> sendPassword()
        }
    }

    private fun updateState(password: String? = null, confirmPassword: String? = null) {
        _state.update { currentState ->
            val newPassword = password ?: currentState.password
            val newConfirmPassword = confirmPassword ?: currentState.confirmPassword

            val passwordStrength = PasswordValidator().isValid(newPassword)
            val isPasswordValid = passwordStrength.isPasswordWeak || passwordStrength.isPasswordStrong
            val isConfirmPasswordValid = newPassword == newConfirmPassword
            val isActiveButton = newPassword.isNotEmpty() &&
                newConfirmPassword.isNotEmpty() &&
                isPasswordValid && isConfirmPasswordValid

            currentState.copy(
                password = newPassword,
                confirmPassword = newConfirmPassword,
                isInputPasswordValid = isPasswordValid,
                isConfirmPassword = isConfirmPasswordValid,
                passwordRequirements = passwordStrength,
                isActiveButton = isActiveButton
            )
        }
    }

    private fun onPasswordSet() {
        val isValid = state.value.isInputPasswordValid && state.value.isConfirmPassword
        _state.update { currentState ->
            currentState.copy(
                isPasswordSet = isValid,
                isAbleToContinue = true
            )
        }
    }

    private fun sendPassword() {
        val password = state.value.password
        val pesel = registrationSessionRepository.getUser()?.pesel ?: ""

        viewModelScope.launch {
            val result = setPasswordUseCase.invoke(pesel = pesel, password = password)
            when (result) {
                is Result.Success -> {
                    clearSessionUseCase.invoke()
                    Timber.d("Password set successfully")
                }

                is Result.Error -> {
                    when (result.error) {
                        NetworkError.DATA_NOT_FOUND -> Timber.d("Client not found")
                        NetworkError.DATA_CONFLICT -> Timber.d("Password is already set (conflict)")
                        NetworkError.VALIDATION_FAILED -> Timber.d("Validation failed or email not verified")
                        else -> Timber.d("Unknown error")
                    }
                }
            }
        }
    }
}
