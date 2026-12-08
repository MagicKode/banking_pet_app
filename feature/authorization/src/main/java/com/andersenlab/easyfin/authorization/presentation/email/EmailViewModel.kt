package com.andersenlab.easyfin.authorization.presentation.email

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.domain.usecase.GetIsEmailRegisteredUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.RegisterUserUseCase
import com.andersenlab.easyfin.core.RegexPatterns
import com.andersenlab.easyfin.authorization.presentation.email.state.EmailEvents
import com.andersenlab.easyfin.authorization.presentation.email.state.EmailState
import com.andersenlab.easyfin.core.domain.model.NetworkError
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class EmailViewModel @Inject constructor(
    private val getIsEmailRegisteredUseCase: GetIsEmailRegisteredUseCase,
    private val registrationSessionRepository: RegistrationSessionRepository,
    private val registerUseCase: RegisterUserUseCase,
) : ViewModel(), EmailEvents {

    private val _state = MutableStateFlow(EmailState())
    val state: StateFlow<EmailState> = _state

    override fun onEmailUpdated(email: String) {
        updateEmail(email)
        validateEmail()
        validateButton()
    }

    override fun onCheck(onContinue: () -> Unit) {
        viewModelScope.launch {
            validateEmailFromBE(onContinue)
        }
    }

    override fun onCloseNotification() {
        _state.update {
            it.copy(isShowEmailNotification = false)
        }
    }

    override fun onCloseServerNotification() {
        _state.update {
            it.copy(isShowServerNotification = false)
        }
    }

    override fun onCloseSignUpNotification() {
        _state.update {
            it.copy(isShowSignUpNotification = false)
        }
    }

    private fun updateEmail(email: String) {
        _state.update { currentState ->
            currentState.copy(
                email = email
            )
        }
    }

    private fun validateEmail() {
        val isValid = state.value.email.run {
            matches(Regex(RegexPatterns.EMAIL)) || isEmpty()
        }
        _state.update { currentState ->
            currentState.copy(isEmailValid = isValid)
        }
    }

    private fun validateButton() {
        val isValid = state.value.isEmailValid && state.value.email.isNotEmpty()
        _state.update { currentState ->
            currentState.copy(isActiveButton = isValid)
        }
    }

    private suspend fun validateEmailFromBE(onContinue: () -> Unit) {
        withContext(Dispatchers.IO) {
            when (
                getIsEmailRegisteredUseCase.invoke(email = state.value.email)
            ) {
                is Result.Success -> {
                    _state.update {
                        it.copy(isShowEmailNotification = true)
                    }
                }

                is Result.Error -> {
                    updateUserData()
                    registerUser(onContinue)
                }
            }
        }
    }

    private fun updateUserData() {
        registrationSessionRepository.updateUser {
            copy(
                email = _state.value.email
            )
        }
    }

    private fun registerUser(onContinue: () -> Unit) {
        registrationSessionRepository.getUser()?.let {
            viewModelScope.launch {
                val result = registerUseCase.invoke(it)
                when (result) {
                    is Result.Success -> {
                        updateRegisteredUserState()
                        withContext(Dispatchers.Main) { onContinue() }
                        Timber.log(1, "SetPasswordViewModel", "User successfully register")
                    }

                    is Result.Error -> {
                        showSignUpErrorNotification()
                        when (result.error) {
                            RootError.NetworkError.VALIDATION_FAILED -> Timber.d("Registration failed")
                            else -> Timber.d("Unknown error")
                        }
                    }
                }
            }
        }
    }

    private fun updateRegisteredUserState() {
        _state.update { currentState ->
            currentState.copy(isRegisteredUser = true)
        }
    }

    private fun showSignUpErrorNotification() {
        _state.update {
            it.copy(isShowSignUpNotification = true)
        }
    }
}
