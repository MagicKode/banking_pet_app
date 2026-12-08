package com.andersenlab.easyfin.account.impl.presentation.createaccount.confirmaccountcreation

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.account.api.presentation.AccountCardUiModel
import com.andersenlab.easyfin.account.impl.domain.repository.CreateAccountSessionRepository
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.repository.LocalUserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class ConfirmAccountCreationViewModel @Inject constructor(
    private val createAccountSessionRepository: CreateAccountSessionRepository,
    private val accountRepository: AccountRepository,
    private val localUserRepository: LocalUserRepository,
) : BaseViewModel<ConfirmAccountCreationState, ConfirmAccountCreationEvent, ConfirmAccountCreationEffect>() {

    override fun produceInitialState(): ConfirmAccountCreationState = loadAccountTypeForInitState()

    override fun handleEvent(event: ConfirmAccountCreationEvent, state: ConfirmAccountCreationState) {
        when (event) {
            ConfirmAccountCreationEvent.OnNavigateBackButton -> sendEffect(ConfirmAccountCreationEffect.NavigateBack)

            ConfirmAccountCreationEvent.OnSuccessNotificationDialogClick -> onSuccessNotification()

            ConfirmAccountCreationEvent.OnAcceptPrivacyPolicyCheckboxClick -> acceptPrivacyPolicy()

            ConfirmAccountCreationEvent.OnPrivacyPolicyTextClick -> {
                sendEffect(ConfirmAccountCreationEffect.NavigateToPrivacyPolicyText)
            }

            ConfirmAccountCreationEvent.OnDismissErrorDialog -> sendEffect(ConfirmAccountCreationEffect.NavigateToMain)

            ConfirmAccountCreationEvent.OnContinueButtonClick -> createAccount()
        }
    }

    private fun loadAccountTypeForInitState(): ConfirmAccountCreationState {
        val accountCurrency = createAccountSessionRepository.getAccountCreationParameters()?.accountCurrency
        return when (accountCurrency) {
            Currency.PLN -> ConfirmAccountCreationState(
                loadingState = LoadingState.OnSuccess
            )

            Currency.USD -> ConfirmAccountCreationState(
                accountOptions = AccountCardUiModel.Currency(currency = Currency.USD),
                loadingState = LoadingState.OnSuccess
            )

            Currency.EUR -> ConfirmAccountCreationState(
                accountOptions = AccountCardUiModel.Currency(currency = Currency.EUR),
                loadingState = LoadingState.OnSuccess
            )

            null -> ConfirmAccountCreationState(
                loadingState = LoadingState.OnError
            )
        }
    }

    private fun acceptPrivacyPolicy() {
        createAccountSessionRepository.updateAccountCreationParameters {
            copy(isPrivacyPolicyAccepted = isPrivacyPolicyAccepted.not())
        }
        setState {
            copy(
                isPolicyAccepted = isPolicyAccepted.not(),
                isContinueButtonEnabled = isPolicyAccepted.not(),
            )
        }
    }

    private fun createAccount() {
        setState { copy(loadingState = LoadingState.Loading) }
        viewModelScope.launch {
            val clientSub: String = localUserRepository.getUserSub()!!
            val result = accountRepository.createAccount(
                clientSub = clientSub,
                accountType = createAccountSessionRepository.getAccountCreationParameters()!!.accountType!!.stringValue,
                currency = uiState.value.accountOptions.currency.toString(),
            )
            when (result) {
                is Result.Error -> {
                    setState { copy(loadingState = LoadingState.OnError) }
                }

                is Result.Success -> {
                    createAccountSessionRepository.updateAccountCreationParameters {
                        copy(newAccountNumber = result.data.accountNumber)
                    }
                    setState {
                        copy(
                            isNotificationAfterCreationActive = isNotificationAfterCreationActive.not(),
                            loadingState = LoadingState.OnSuccess,
                        )
                    }
                }
            }
        }
    }

    private fun onSuccessNotification() {
        sendEffect(
            ConfirmAccountCreationEffect.NavigateToAccountDetails(
                accountNumber = createAccountSessionRepository.getAccountCreationParameters()!!.newAccountNumber!!
            )
        )
    }
}
