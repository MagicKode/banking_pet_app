package com.andersenlab.easyfin.authorization.presentation.phonenumber

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.domain.usecase.GetIsPhoneNumberRegisteredUseCase
import com.andersenlab.easyfin.core.RegexPatterns
import com.andersenlab.easyfin.authorization.presentation.phonenumber.state.PhoneNumberEvents
import com.andersenlab.easyfin.authorization.presentation.phonenumber.state.PhoneNumberState
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PhoneNumberViewModel @Inject constructor(
    private val getIsPhoneNumberRegisteredUseCase: GetIsPhoneNumberRegisteredUseCase,
    private val registrationSessionRepository: RegistrationSessionRepository,
) : ViewModel(), PhoneNumberEvents {

    private val _state = MutableStateFlow(PhoneNumberState())
    val state: StateFlow<PhoneNumberState> = _state

    private fun updatePhoneNumber(phoneNumber: String) {
        _state.update { currentState ->
            currentState.copy(phoneNumber = phoneNumber)
        }
    }

    private fun validatePhoneNumber() {
        val isValid = state.value.phoneNumber.matches(Regex(RegexPatterns.PHONE))
        _state.update { currentState ->
            currentState.copy(isPostcodeValid = isValid)
        }
    }

    private fun validateButton() {
        val phoneNumber = state.value.phoneNumber
        val isValid = state.value.isPhoneNumberValid &&
            phoneNumber.isNotEmpty() &&
            phoneNumber.length == 9
        _state.update { currentState ->
            currentState.copy(isActiveButton = isValid)
        }
    }

    override fun onPhoneNumberChanged(phoneNumber: String) {
        updatePhoneNumber(phoneNumber)
        validatePhoneNumber()
        validateButton()
    }

    override fun onCheck(onContinue: () -> Unit) {
        viewModelScope.launch {
            when (getIsPhoneNumberRegisteredUseCase.invoke(state.value.phoneNumber)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(isShowPhoneNotification = true)
                    }
                }

                is Result.Error -> {
                    updateUserData()
                    onContinue()
                }
            }
        }
    }

    override fun onCloseNotification() {
        _state.update {
            it.copy(isShowPhoneNotification = false)
        }
    }

    private fun updateUserData() {
        registrationSessionRepository.updateUser {
            copy(
                phoneNumber = _state.value.phoneNumber
            )
        }
    }
}
