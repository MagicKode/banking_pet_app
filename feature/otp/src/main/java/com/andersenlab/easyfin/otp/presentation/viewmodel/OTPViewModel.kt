package com.andersenlab.easyfin.otp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.core.domain.model.FeatureType
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import com.andersenlab.easyfin.otp.domain.usecase.IsEmailOtpValidUseCase
import com.andersenlab.easyfin.otp.domain.usecase.IsOtpValidUseCase
import com.andersenlab.easyfin.otp.domain.usecase.RequestEmailOtpUseCase
import com.andersenlab.easyfin.otp.domain.usecase.RequestOtpUseCase
import com.andersenlab.easyfin.otp.presentation.OtpState
import com.andersenlab.easyfin.otp.presentation.events.OTPViewModelEvents
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class OTPViewModel @Inject constructor(
    private val requestOtpUseCase: RequestOtpUseCase,
    private val checkIsOtpValidUseCase: IsOtpValidUseCase,
    private val requestEmailOtpUseCase: RequestEmailOtpUseCase,
    private val checkIsEmailOtpValidUseCase: IsEmailOtpValidUseCase,
    private val registrationSessionRepository: RegistrationSessionRepository,
) : ViewModel(), OTPViewModelEvents {

    private val _state = MutableStateFlow(OtpState())
    val state: StateFlow<OtpState> = _state

    override fun onUpdateOtp(otp: String) {
        _state.update {
            it.copy(otp = otp, otpPayload = state.value.otpPayload.copy(otp = otp), isOtpUpdated = true)
        }
    }

    override fun onUpdateState(feature: FeatureType, pesel: String) {
        val user = registrationSessionRepository.getUser()

        val finalPesel = when (feature) {
            FeatureType.RESET_PASSWORD -> pesel
            FeatureType.SIGNUP -> user?.pesel ?: ""
        }

        val email = user?.email.orEmpty()
        val firstName = user?.firstName.orEmpty()
        val lastName = user?.lastName.orEmpty()

        _state.update {
            it.copy(
                feature = feature,
                pesel = finalPesel,
                email = email,
                firstName = firstName,
                lastName = lastName,
            )
        }
    }

    private fun updateIsOtpValid(value: Boolean) {
        _state.update {
            it.copy(isOtpValid = value, isOtpValidated = true)
        }
    }

    override fun onUpdateIsOtpUpdated(value: Boolean) {
        _state.update {
            it.copy(isOtpUpdated = value)
        }
    }

    override fun onUpdateIsOtpValidated(value: Boolean) {
        _state.update {
            it.copy(isOtpValidated = value)
        }
    }

    override fun onRequestOtp() {
        val currentState = _state.value

        viewModelScope.launch {
            when (state.value.feature) {
                FeatureType.RESET_PASSWORD -> {
                    when (requestOtpUseCase.invoke(currentState.pesel)) {
                        is Result.Success -> Timber.d("OTP send successfully")
                        is Result.Error -> Timber.d(
                            "OTP send error: Validation failed (invalid PESEL) or password is not yet set"
                        )
                    }
                }

                FeatureType.SIGNUP -> {
                    when (
                        requestEmailOtpUseCase.invoke(
                        currentState.email,
                        currentState.pesel,
                        currentState.firstName,
                        currentState.lastName
                    )
                    ) {
                        is Result.Success -> Timber.d("OTP send successfully")
                        is Result.Error -> Timber.d(
                            "OTP send error: Validation failed (invalid PESEL) or password is not yet set"
                        )
                    }
                }
            }
        }
    }

    override fun onValidateOtp() {
        val currentState = _state.value

        viewModelScope.launch {
            when (state.value.feature) {
                FeatureType.RESET_PASSWORD -> {
                    when (val result = checkIsOtpValidUseCase.invoke(currentState.pesel, currentState.otp)) {
                        is Result.Success -> {
                            Timber.d("OTP is valid")
                            updateIsOtpValid(true)
                        }

                        is Result.Error -> {
                            when (result.error) {
                                NetworkError.DATA_NOT_FOUND -> {
                                    Timber.d("OTP not found or client not found")
                                    updateIsOtpValid(false)
                                }

                                NetworkError.VALIDATION_FAILED -> {
                                    Timber.d("Validation failed or incorrect OTP")
                                    updateIsOtpValid(false)
                                }

                                else -> Timber.d("Unknown error")
                            }
                        }
                    }
                }
// TODO add updateIsOtpValid(true) into else before demo
                FeatureType.SIGNUP -> {
                    when (val result = checkIsEmailOtpValidUseCase.invoke(currentState.pesel, currentState.otp)) {
                        is Result.Success -> {
                            Timber.d("OTP is valid")
                            updateIsOtpValid(true)
                        }

                        is Result.Error -> {
                            when (result.error) {
                                NetworkError.DATA_NOT_FOUND -> {
                                    Timber.d("OTP not found or client not found")
                                    updateIsOtpValid(false)
                                }

                                NetworkError.VALIDATION_FAILED -> {
                                    Timber.d("Validation failed or incorrect OTP")
                                    updateIsOtpValid(false)
                                }

                                else -> {
                                    Timber.d("Unknown error")
                                    updateServerError()
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private fun updateServerError() {
        _state.update { currentState ->
            currentState.copy(isServerError = true)
        }
    }
}
