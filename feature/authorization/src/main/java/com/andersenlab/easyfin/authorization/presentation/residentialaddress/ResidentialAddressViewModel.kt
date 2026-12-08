package com.andersenlab.easyfin.authorization.presentation.residentialaddress

import androidx.lifecycle.ViewModel
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.core.RegexPatterns
import dagger.hilt.android.lifecycle.HiltViewModel
import com.andersenlab.easyfin.authorization.presentation.residentialaddress.state.ResidentialAddressEvents
import com.andersenlab.easyfin.authorization.presentation.residentialaddress.state.ResidentialAddressState
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ResidentialAddressViewModel @Inject constructor(
    private val registrationSessionRepository: RegistrationSessionRepository,
) : ViewModel(), ResidentialAddressEvents {

    private val _state = MutableStateFlow(ResidentialAddressState())
    val state: StateFlow<ResidentialAddressState> = _state

    private fun updatePostcode(newPostcode: String) {
        _state.update { currentState ->
            currentState.copy(postcode = newPostcode)
        }
    }

    private fun updateStreetName(newStreetName: String) {
        _state.update { currentState ->
            currentState.copy(streetName = newStreetName)
        }
    }

    private fun updateBuildingNumber(newBuildingNumber: String) {
        _state.update { currentState ->
            currentState.copy(buildingNumber = newBuildingNumber)
        }
    }

    private fun updateApartmentNumber(newApartmentNumber: String) {
        _state.update { currentState ->
            currentState.copy(apartmentNumber = newApartmentNumber)
        }
    }

    private fun updateCity(newCity: String) {
        _state.update { currentState ->
            currentState.copy(city = newCity)
        }
    }

    private fun validatePostcode() {
        val isValid = state.value.postcode.run {
            matches(Regex(RegexPatterns.POSTCODE)) || isEmpty()
        }
        _state.update { currentState ->
            currentState.copy(isPostcodeValid = isValid)
        }
    }

    private fun validateStreetName() {
        val validation = streetNameValidator(state.value.streetName)
        _state.update { currentState ->
            currentState.copy(
                isStreetNameValid = validation.first,
                errorText = validation.second
            )
        }
    }

    private fun validateBuildingNumber() {
        val isValid = state.value.buildingNumber.run {
            matches(Regex(RegexPatterns.BUILDING_APARTMENT_IDENTIFIER)) || isEmpty()
        }
        _state.update { currentState ->
            currentState.copy(isBuildingNumberValid = isValid)
        }
    }

    private fun validateApartmentNumber() {
        val isValid = state.value.apartmentNumber.run {
            matches(Regex(RegexPatterns.BUILDING_APARTMENT_IDENTIFIER)) || isEmpty()
        }
        _state.update { currentState ->
            currentState.copy(isApartmentNumberValid = isValid)
        }
    }

    private fun validateCity() {
        val isValid = state.value.city.run {
            matches(Regex(RegexPatterns.CITY)) || isEmpty()
        }
        _state.update { currentState ->
            currentState.copy(isCityValid = isValid)
        }
    }

    private fun validateButton() {
        val isValid = state.value.isPostcodeValid &&
            state.value.isStreetNameValid && state.value.streetName.isNotEmpty() &&
            state.value.isBuildingNumberValid && state.value.buildingNumber.isNotEmpty() &&
            state.value.isApartmentNumberValid &&
            state.value.isCityValid && state.value.city.isNotEmpty()
        _state.update { currentState ->
            currentState.copy(isActiveButton = isValid)
        }
    }

    private fun streetNameValidator(streetName: String): Pair<Boolean, Int> {
        return when {
            streetName.isEmpty() -> true to state.value.errorText
            streetName.length !in 2..56 -> false to R.string.sign_up_error_two_street_name
            streetName.matches(Regex(RegexPatterns.STREET)).not() -> false to R.string.sign_up_error_one_street_name
            else -> true to state.value.errorText
        }
    }

    override fun onPostcodeUpdated(newPostcode: String) {
        updatePostcode(newPostcode)
        validatePostcode()
        validateButton()
    }

    override fun onStreetNameUpdated(newStreetName: String) {
        updateStreetName(newStreetName)
        validateStreetName()
        validateButton()
    }

    override fun onBuildingNumberUpdated(newBuildingNumber: String) {
        updateBuildingNumber(newBuildingNumber)
        validateBuildingNumber()
        validateButton()
    }

    override fun onApartmentNumberUpdated(newApartmentNumber: String) {
        updateApartmentNumber(newApartmentNumber)
        validateApartmentNumber()
        validateButton()
    }

    override fun onCityUpdated(newCity: String) {
        updateCity(newCity)
        validateCity()
        validateButton()
    }

    override fun updateUserData() {
        val currentState = _state.value
        registrationSessionRepository.updateUser {
            copy(
                postcode = currentState.postcode,
                streetName = currentState.streetName,
                buildingNumber = currentState.buildingNumber,
                apartmentNumber = currentState.apartmentNumber,
                city = currentState.city
            )
        }
    }
}
