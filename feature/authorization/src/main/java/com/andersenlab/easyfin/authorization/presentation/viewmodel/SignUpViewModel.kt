package com.andersenlab.easyfin.authorization.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.core.presentation.validators.PeselValidatorImpl
import com.andersenlab.easyfin.authorization.data.event.SignUpViewModelEvents
import com.andersenlab.easyfin.authorization.domain.usecase.GetIsPeselValidUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.GetIsPeselRegisteredUseCase
import com.andersenlab.easyfin.authorization.presentation.state.SignUpState
import com.andersenlab.easyfin.core.RegexPatterns
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar
import javax.inject.Inject
import kotlin.text.Regex

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val getIsPeselValidUseCase: GetIsPeselValidUseCase,
    private val getIsUserWithPeselRegisteredUseCase: GetIsPeselRegisteredUseCase,
    private val registrationSessionRepository: RegistrationSessionRepository,
) : ViewModel(), SignUpViewModelEvents {
    private val _state = MutableStateFlow(SignUpState())
    val state: StateFlow<SignUpState> = _state

    override fun onFirstNameUpdated(firstName: String) {
        updateFirstName(firstName)
        validateFirstName()
        validateButton()
    }

    private fun validateFirstName() {
        val validation = nameValidator(state.value.user.firstName)
        _state.update {
            it.copy(
                isInputFirstNameValid = validation.first,
                errorText = validation.second
            )
        }
    }

    private fun updateFirstName(value: String) {
        _state.update {
            it.copy(user = state.value.user.copy(firstName = value))
        }
    }

    override fun onMiddleNameUpdated(middleName: String) {
        updateMiddleName(middleName)
        validateMiddleName()
        validateButton()
    }

    private fun validateMiddleName() {
        val validation = nameValidator(state.value.user.middleName)
        _state.update {
            it.copy(
                isInputMiddleNameValid = validation.first,
                errorText = validation.second
            )
        }
    }

    private fun updateMiddleName(value: String) {
        _state.update {
            it.copy(user = state.value.user.copy(middleName = value))
        }
    }

    override fun onLastNameUpdated(lastName: String) {
        updateLastName(lastName)
        validateLastName()
        validateButton()
    }

    private fun validateLastName() {
        val validation = nameValidator(state.value.user.lastName)
        _state.update {
            it.copy(
                isInputLastNameValid = validation.first,
                errorText = validation.second
            )
        }
    }

    private fun updateLastName(value: String) {
        _state.update {
            it.copy(user = state.value.user.copy(lastName = value))
        }
    }

    private fun nameValidator(name: String): Pair<Boolean, Int> {
        return when {
            name.isEmpty() -> true to state.value.errorText
            name.length !in 1..50 -> false to R.string.signup_incorrect_length
            name.matches(Regex(RegexPatterns.NAME)).not() -> false to R.string.signup_incorrect_contains
            else -> true to state.value.errorText
        }
    }

    override fun onDateOfBirthUpdated(dateOfBirth: String) {
        updateDateOfBirth(dateOfBirth)
        validateDateOfBirth()
        validateButton()
    }

    private fun validateDateOfBirth() {
        val parts = _state.value.user.dateOfBirth.split("-")
        val birthYear = parts[0].toInt()
        val birthMonth = parts[1].toInt() - 1
        val birthDay = parts[2].toInt()

        val currentDate = Calendar.getInstance()

        val birthDate = Calendar.getInstance().apply {
            set(birthYear, birthMonth, birthDay)
        }

        var age = currentDate.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR)

        if (currentDate.get(Calendar.MONTH) < birthDate.get(Calendar.MONTH) ||
            (
                currentDate.get(Calendar.MONTH) == birthDate.get(Calendar.MONTH) &&
                    currentDate.get(Calendar.DAY_OF_MONTH) < birthDate.get(Calendar.DAY_OF_MONTH)
                )
        ) {
            age--
        }

        if (age >= 18) {
            _state.update {
                it.copy(isInputSelectedDateValid = true)
            }
        } else {
            _state.update {
                it.copy(isInputSelectedDateValid = false)
            }
        }
    }

    private fun updateDateOfBirth(value: String) {
        _state.update {
            it.copy(user = state.value.user.copy(dateOfBirth = value))
        }
    }

    override fun onPeselUpdated(pesel: String) {
        updatePesel(pesel)
        validatePesel()
        validateButton()
    }

    private fun validatePesel() {
        val peselValidator = PeselValidatorImpl()
        val isValid = peselValidator.isValid(state.value.user.pesel)

        _state.update {
            val validation = peselValidator(state.value.user.pesel, isValid)
            it.copy(isInputPeselValid = validation.first)
        }
    }

    private fun updatePesel(value: String) {
        _state.update {
            it.copy(user = state.value.user.copy(pesel = value))
        }
    }

    private fun peselValidator(pesel: String, isValid: Boolean): Pair<Boolean, Int> {
        return when {
            pesel.isEmpty() -> true to R.string.empty_string
            isValid.not() -> false to R.string.pesel_error_improper_format
            else -> true to R.string.empty_string
        }
    }

    override fun onPrivacyUpdated() {
        _state.update { currentState ->
            currentState.copy(
                isPrivacyAccepted = !currentState.isPrivacyAccepted
            )
        }
        validateButton()
    }

    private fun validateButton() {
        val isValid = state.value.isInputPeselValid && state.value.isInputFirstNameValid &&
            state.value.isInputMiddleNameValid && state.value.isInputLastNameValid &&
            state.value.isInputSelectedDateValid && state.value.user.pesel.isNotEmpty() &&
            state.value.user.firstName.isNotEmpty() && state.value.user.lastName.isNotEmpty() &&
            state.value.user.dateOfBirth.isNotEmpty() && state.value.isPrivacyAccepted

        _state.update {
            it.copy(isActiveButton = isValid)
        }
    }

    override fun checkPesel(onContinue: () -> Unit) {
        viewModelScope.launch {
            validatePeselFromBESide()
            if (state.value.isAbleToContinue) {
                validateIsUserPeselRegistered()
                if (state.value.isAbleToContinue) {
                    updateUser()
                    onContinue()
                }
            }
        }
    }

    private suspend fun validatePeselFromBESide() {
        withContext(Dispatchers.IO) {
            when (getIsPeselValidUseCase(state.value.user.pesel)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(isAbleToContinue = true)
                    }
                }

                is Result.Error -> {
                    _state.update {
                        it.copy(isShowPeselValidationNotification = true)
                    }
                }
            }
        }
    }

    private suspend fun validateIsUserPeselRegistered() {
        _state.update {
            it.copy(isAbleToContinue = false)
        }

        withContext(Dispatchers.IO) {
            when (getIsUserWithPeselRegisteredUseCase(state.value.user.pesel)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(isShowPeselAlreadyRegistered = true)
                    }
                }

                is Result.Error -> {
                    _state.update {
                        it.copy(isAbleToContinue = true)
                    }
                }
            }
        }
    }

    override fun closePeselValidationErrorNotification() {
        _state.update {
            it.copy(isShowPeselValidationNotification = false)
        }
    }

    override fun closeUserPeselRegisteredNotification() {
        _state.update {
            it.copy(isShowPeselAlreadyRegistered = false)
        }
    }

    private fun updateUser() {
        val currentState = _state.value.user
        registrationSessionRepository.updateUser {
            copy(
                firstName = currentState.firstName,
                middleName = currentState.middleName,
                lastName = currentState.lastName,
                dateOfBirth = currentState.dateOfBirth,
                pesel = currentState.pesel
            )
        }
    }
}
