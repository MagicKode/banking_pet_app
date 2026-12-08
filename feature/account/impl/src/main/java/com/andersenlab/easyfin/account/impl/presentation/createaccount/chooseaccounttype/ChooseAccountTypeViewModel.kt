package com.andersenlab.easyfin.account.impl.presentation.createaccount.chooseaccounttype

import BaseViewModel
import com.andersenlab.easyfin.account.api.domain.model.AccountType
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.account.api.presentation.AccountCardUiModel
import com.andersenlab.easyfin.account.impl.domain.repository.CreateAccountSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class ChooseAccountTypeViewModel @Inject constructor(
    private val createAccountSessionRepository: CreateAccountSessionRepository
) : BaseViewModel<ChooseAccountTypeState, ChooseAccountTypeEvent, ChooseAccountTypeEffect>() {
    override fun produceInitialState(): ChooseAccountTypeState = ChooseAccountTypeState()

    override fun handleEvent(event: ChooseAccountTypeEvent, state: ChooseAccountTypeState) {
        when (event) {
            is ChooseAccountTypeEvent.OnNavigateBackButton -> {
                sendEffect(ChooseAccountTypeEffect.OnNavigateBackButton)
            }

            is ChooseAccountTypeEvent.OnContinueButton -> {
                when (uiState.value.selectedAccountType) {
                    is AccountCardUiModel.Current -> {
                        createAccountSessionRepository.updateAccountCreationParameters {
                            copy(accountCurrency = Currency.PLN, accountType = AccountType.CURRENT)
                        }
                        sendEffect(ChooseAccountTypeEffect.NavigateToConfirmAccountCreationScreen)
                        resetState()
                    }

                    is AccountCardUiModel.Currency -> {
                        createAccountSessionRepository.updateAccountCreationParameters {
                            copy(accountType = AccountType.CURRENCY)
                        }
                        sendEffect(ChooseAccountTypeEffect.NavigateToSelectCurrencyScreen)
                        resetState()
                    }

                    null -> throw NoSuchElementException("There is no such account type.")
                }
            }

            is ChooseAccountTypeEvent.ChooseAccount -> {
                if (createAccountSessionRepository.getAccountCreationParameters() == null) {
                    createAccountSessionRepository.produceInitParameters()
                }
                setState {
                    copy(
                        selectedAccountType = event.newAccountType,
                        isContinueButtonEnabled = true,
                    )
                }
            }
        }
    }

    private fun resetState() {
        setState { ChooseAccountTypeState() }
    }
}
