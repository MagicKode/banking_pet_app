package com.andersenlab.easyfin.authorization.presentation.setpasscode.repeatpasscode

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.domain.repository.AuthorizationRepository
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.repository.RegistrationSessionRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = RepeatPasscodeViewModel.RepeatPasscodeViewModelFactory::class)
internal class RepeatPasscodeViewModel @AssistedInject constructor(
    @Assisted private val firstPasscode: String,
    private val authRepository: AuthorizationRepository,
    private val registrationSessionRepository: RegistrationSessionRepository
) : BaseViewModel<RepeatPasscodeState, RepeatPasscodeEvent, RepeatPasscodeEffect>() {
    override fun produceInitialState(): RepeatPasscodeState = RepeatPasscodeState()

    override fun handleEvent(event: RepeatPasscodeEvent, state: RepeatPasscodeState) {
        when (event) {
            is RepeatPasscodeEvent.OnNavigateBackButton -> sendEffect(RepeatPasscodeEffect.NavigateBack)
            is RepeatPasscodeEvent.OnSecondPasscodeInsertion -> onSecondPasscodeInsertion(event)
            is RepeatPasscodeEvent.OnContinueButton -> {
                viewModelScope.launch {
                    setState { copy(loadingState = LoadingState.Loading) }
                    val pesel = registrationSessionRepository.getUser()?.pesel ?: "" // TODO get from datastore in advance
                    val result = authRepository.setPasscode(pesel = pesel, passcode = uiState.value.passcode)
                    when (result) {
                        is Result.Error -> {

                            setState { copy(loadingState = LoadingState.OnError) }
                        }
                        is Result.Success -> {
                            setState { copy(loadingState = LoadingState.OnSuccess) }
                            sendEffect(RepeatPasscodeEffect.NavigateToSuccessSignUp)
                        }
                    }
                }
            }

            RepeatPasscodeEvent.OnDismissErrorDialog -> sendEffect(RepeatPasscodeEffect.NavigateBack)
        }
    }

    private fun onSecondPasscodeInsertion(event: RepeatPasscodeEvent.OnSecondPasscodeInsertion) {
        setState {
            copy(
                isContinueButtonEnabled = event.passcode.length == uiState.value.passcodeSize &&
                        event.passcode == firstPasscode,
                arePasscodesDifferent = event.passcode != firstPasscode,
                passcode = event.passcode,
            )
        }
    }

    @AssistedFactory
    interface RepeatPasscodeViewModelFactory {
        fun create(firstPasscode: String): RepeatPasscodeViewModel
    }
}
