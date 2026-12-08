package com.andersenlab.easyfin.authorization.presentation.firstlogin.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.presentation.firstlogin.events.FirstLogInViewModelEvents
import com.andersenlab.easyfin.authorization.presentation.firstlogin.states.FirstLogInScreensState
import com.andersenlab.easyfin.core.presentation.validators.PasswordRequirements
import com.andersenlab.easyfin.core.presentation.validators.PasswordValidatorQualifier
import com.andersenlab.easyfin.core.presentation.validators.Validator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FirstLogInViewModel @Inject constructor(
    @PasswordValidatorQualifier private val passwordValidator: Validator<String, PasswordRequirements>,
) : ViewModel(), FirstLogInViewModelEvents {

    private val _state = MutableStateFlow(FirstLogInScreensState())
    val state = _state.asStateFlow()

    private val navMessagesChannel = Channel<String>()
    val navMessages = navMessagesChannel.receiveAsFlow()

    override fun navigateToRoute(navRoute: String) {
        viewModelScope.launch {
            navMessagesChannel.send(navRoute)
        }
    }

    override fun updateNewPassword(newPassword: String) {
        _state.update {
            it.copy(newPasswordState = newPassword)
        }
        validateNewPassword(newPassword)
    }

    private fun validateNewPassword(newPassword: String) {
        val passwordProperties = passwordValidator.isValid(newPassword)

        _state.update {
            it.copy(passwordProperties = passwordProperties)
        }
    }

    override fun updateConfirmPassword(newPassword: String) {
        _state.update {
            it.copy(confirmPasswordState = newPassword)
        }
    }

    override fun validateConfirmPassword() {
        val isValid = state.value.newPasswordState == state.value.confirmPasswordState
        _state.update {
            it.copy(isConfirmPasswordValid = isValid)
        }
    }
}
