package com.andersenlab.easyfin.account.impl.presentation.createaccount.selectaccountcurrency

import BaseViewModel
import com.andersenlab.easyfin.account.impl.domain.repository.CreateAccountSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class SelectAccountCurrencyViewModel @Inject constructor(
    private val createAccountSessionRepository: CreateAccountSessionRepository
) : BaseViewModel<SelectAccountCurrencyState, SelectAccountCurrencyEvent, SelectAccountCurrencyEffect>() {

    override fun produceInitialState(): SelectAccountCurrencyState = SelectAccountCurrencyState()

    override fun handleEvent(event: SelectAccountCurrencyEvent, state: SelectAccountCurrencyState) {
        when (event) {
            is SelectAccountCurrencyEvent.SelectCurrency -> {
                createAccountSessionRepository.updateAccountCreationParameters {
                    copy(accountCurrency = event.currency.mapToCurrency())
                }
                setState { copy(selectedCurrency = event.currency, isContinueButtonEnabled = true) }
            }

            is SelectAccountCurrencyEvent.OnContinueButton -> {
                sendEffect(SelectAccountCurrencyEffect.OnContinueButton)
                resetState()
            }

            is SelectAccountCurrencyEvent.OnNavigateBackButton -> {
                sendEffect(SelectAccountCurrencyEffect.OnNavigateBackButton)
            }
        }
    }

    private fun resetState() {
        setState { SelectAccountCurrencyState() }
    }
}
