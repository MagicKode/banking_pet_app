package com.andersenlab.easyfin.authorization.presentation.idinformation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.authorization.domain.usecase.GetCountryUseCase
import com.andersenlab.easyfin.authorization.domain.usecase.GetIsDocumentNumberRegisteredUseCase
import com.andersenlab.easyfin.core.RegexPatterns
import com.andersenlab.easyfin.authorization.presentation.idinformation.state.IdInformationEvents
import com.andersenlab.easyfin.authorization.presentation.idinformation.state.IdInformationState
import com.andersenlab.easyfin.core.DateFormat
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class IdInformationViewModel @Inject constructor(
    private val getCountryUseCase: GetCountryUseCase,
    private val getIsDocumentNumberRegisteredUseCase: GetIsDocumentNumberRegisteredUseCase,
    private val registrationSessionRepository: RegistrationSessionRepository,
) : ViewModel(), IdInformationEvents {

    private val _state = MutableStateFlow(IdInformationState())
    val state: StateFlow<IdInformationState> = _state

    private val _countries = MutableStateFlow<List<Country>>(emptyList())
    val countries: StateFlow<List<Country>> = _countries

    init {
        fetchCountries()
    }

    private fun fetchCountries() {
        viewModelScope.launch {
            when (val countryList = getCountryUseCase()) {
                is Result.Success -> {
                    _countries.emit(countryList.data)
                }

                is Result.Error -> {
                    _countries.emit(emptyList())
                }
            }
        }
    }

    override fun onDocumentUpdated(index: Int) {
        val updatedDocumentType = IdDocumentType.entries[index]
        _state.update { currentState ->
            currentState.copy(
                idDocumentType = updatedDocumentType.name,
                selectedDocumentType = updatedDocumentType.name,
                documentTypeItems = currentState.documentTypeItems.map { item ->
                    item.copy(isSelected = item.text == updatedDocumentType.name)
                }.toImmutableList()
            )
        }
        validateButton()
    }

    private fun updateIdNumber(idNumber: String) {
        _state.update { currentState ->
            currentState.copy(documentNumber = idNumber)
        }
    }

    private fun updateSelectedCountry(selectedCountry: String) {
        _state.update { currentState ->
            currentState.copy(passportCountry = selectedCountry)
        }
    }

    override fun onCountrySearchQueryChanged(query: String) {
        val regexPattern = Regex(RegexPatterns.COUNTRY)
        val isValid = query.matches(regexPattern) || query.isEmpty()

        _state.update { currentState ->
            currentState.copy(isSelectedCountryValid = isValid)
        }
    }

    override fun onCheck(onContinue: () -> Unit) {
        viewModelScope.launch {
            when (getIsDocumentNumberRegisteredUseCase.invoke(state.value.documentNumber)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(isShowDocIDNotification = true)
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
            it.copy(isShowDocIDNotification = false)
        }
    }

    override fun onCountryUpdated(selectedCountry: String) {
        updateSelectedCountry(selectedCountry)
        validateButton()
    }

    private val dateFormat = DateFormat().dateFormat

    private fun validateDate() {
        val (issueDate, expiryDate) = state.value.run { issueDate to expiryDate }

        val parsedIssueDate = issueDate.takeIf { it.isNotEmpty() }?.let { dateFormat.parse(it) }
        val parsedExpiryDate = expiryDate.takeIf { it.isNotEmpty() }?.let { dateFormat.parse(it) }

        val currentDate = Date()
        val maxIssueDateAge = Calendar.getInstance().apply {
            time = currentDate
            add(Calendar.YEAR, -10)
        }.time

        val isIssueDateValid = when {
            parsedIssueDate == null -> true
            parsedIssueDate.after(currentDate) -> false
            parsedIssueDate.before(maxIssueDateAge) -> false
            else -> true
        }

        val isExpiryDateValid = when {
            parsedExpiryDate == null -> true
            parsedIssueDate == null -> parsedExpiryDate.after(currentDate)
            else -> parsedExpiryDate.after(parsedIssueDate) && parsedExpiryDate.after(currentDate)
        }

        _state.update {
            it.copy(
                isIssueDateValid = isIssueDateValid,
                isExpiryDateValid = isExpiryDateValid
            )
        }
    }

    override fun toggleDropdown() {
        _state.update { currentState ->
            currentState.copy(isDropdownOpen = _state.value.isDropdownOpen.not())
        }
    }

    private fun updateIssueDate(issueDate: String) {
        _state.update { currentState ->
            currentState.copy(issueDate = issueDate)
        }
    }

    private fun updateExpiryDate(expiryDate: String) {
        _state.update { currentState ->
            currentState.copy(expiryDate = expiryDate)
        }
    }

    override fun onDateUpdated(date: String, isIssueDate: Boolean) {
        if (isIssueDate) {
            updateIssueDate(date)
        } else {
            updateExpiryDate(date)
        }
        validateDate()
        validateButton()
    }

    private fun validateIdNumber() {
        val isValid = state.value.documentNumber.run {
            matches(Regex(RegexPatterns.PASSPORT_ID)) || isEmpty()
        }
        _state.update { currentState ->
            currentState.copy(isIdNumberValid = isValid)
        }
    }

    private fun validateButton() {
        val isValid =
            state.value.isIdNumberValid && state.value.documentNumber.isNotEmpty() &&
                state.value.idDocumentType.isNotEmpty() && state.value.passportCountry.isNotEmpty() &&
                state.value.isSelectedCountryValid && state.value.isIssueDateValid && state.value.isExpiryDateValid &&
                state.value.issueDate.isNotEmpty() && state.value.expiryDate.isNotEmpty()
        _state.update { currentState ->
            currentState.copy(isActiveButton = isValid)
        }
    }

    override fun onIdNumberUpdated(idNumber: String) {
        updateIdNumber(idNumber)
        validateIdNumber()
        validateButton()
    }

    private fun updateUserData() {
        val currentState = _state.value
        registrationSessionRepository.updateUser {
            copy(
                idDocumentType = currentState.idDocumentType,
                documentNumber = currentState.documentNumber,
                passportCountry = currentState.passportCountry,
                issueDate = currentState.issueDate,
                expiryDate = currentState.expiryDate
            )
        }
    }
}
