package com.andersenlab.easyfin.account.impl.presentation.accountdetails

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.AccountFlags
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.account.api.domain.usecase.MakeAccountMajorUseCase
import com.andersenlab.easyfin.card.api.domain.repository.CardRepository
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class AccountDetailsViewModel @Inject constructor(
    private val accountRepository: AccountRepository,
    private val cardRepository: CardRepository,
    private val makeAccountMajorUseCase: MakeAccountMajorUseCase,
) : BaseViewModel<AccountDetailsState, AccountDetailsEvent, AccountDetailsEffect>() {

    override fun produceInitialState(): AccountDetailsState = AccountDetailsState()

    override fun handleEvent(event: AccountDetailsEvent, state: AccountDetailsState) {
        when (event) {
            is AccountDetailsEvent.OnLoadAccounts -> fetchAccounts(event.accountNumber)

            is AccountDetailsEvent.OnClickTab -> setState { copy(selectedTabIndex = event.index) }

            AccountDetailsEvent.OnLoadLastTransaction -> {
                // TODO add after BE creation
            }

            AccountDetailsEvent.ToggleMakeAccountMajorDialog -> toggleMakeAccountMajorDialog()

            AccountDetailsEvent.ToggleMakeAccountMajorNotification -> toggleMakeAccountMajorNotification()

            AccountDetailsEvent.OnOpenAccountDialog -> { // event of Open close_dialog
                setState {
                    copy(
                        isCloseAccountDialogActive =
                            uiState.value.isCloseAccountDialogActive.not()
                    )
                }
            }

            is AccountDetailsEvent.OnConfirmCloseAccountDialog -> { // event CONFIRM deletion of the account when clicking on CONFIRM
                onCloseDialogConfirmButton(event.accountNumber)
            }

            AccountDetailsEvent.OnCloseAccountDialog -> { // event CANCEL account closing dialog CANCEL button
                setState {
                    copy(
                        isCloseAccountDialogActive =
                            uiState.value.isCloseAccountDialogActive.not()
                    )
                }
            }

            AccountDetailsEvent.OnOpenConfirmDialog -> { // event OPENING dialogue-notification
                setState {
                    copy(
                        isConfirmAccountCloseDialogActive =
                            uiState.value.isConfirmAccountCloseDialogActive.not()
                    )
                }
            }

            AccountDetailsEvent.OnCloseConfirmDialog -> { // event of CLOSING the dialog-notification when clicking OK
                onCloseConfirmDialog()
            }

            AccountDetailsEvent.OnNavigateBackButton -> {
                sendEffect(AccountDetailsEffect.OnNavigateBackButton)
            }

            AccountDetailsEvent.OnClickAccountStatementTab -> {
                sendEffect(AccountDetailsEffect.NavigateToAccountStatementScreen)
            }

            AccountDetailsEvent.OnCloseErrorDialog -> {
                onCloseErrorDialog()
            }

            is AccountDetailsEvent.MakeAccountMajor -> makeAccountMajor()
        }
    }

    private fun fetchAccounts(accountNumber: String) {
        viewModelScope.launch {

            setState { copy(loadingState = LoadingState.Loading) }

            when (val result = accountRepository.getAccountDetailsByAccountNumber(accountNumber)) {

                is Result.Success -> fetchAccountCards(result, accountNumber)
                is Result.Error -> handleFailureFetchingAccount()
                else -> setState { copy(isError = true) }
            }
        }
    }

    private suspend fun fetchAccountCards(
        result: Result.Success<Account>,
        accountNumber: String
    ) {
        when (val cards = cardRepository.fetchCardsByAccountNumber(accountNumber = accountNumber)) {
            is Result.Success -> setState {
                copy(
                    accountWithCards = mapOf(result.data to cards.data),
                    loadingState = LoadingState.OnSuccess,
                )
            }

            is Result.Error -> setState { copy(isError = true) }
        }
    }

    private fun handleFailureFetchingAccount() {
        setState {
            copy(
                isError = true,
                loadingState = LoadingState.OnError,
                isShowErrorDialog = true
            )
        }
    }

    private fun onCloseDialogConfirmButton(accountNumber: String) {
        setState { copy(isCloseAccountDialogActive = uiState.value.isCloseAccountDialogActive) }

        uiState.value.accountWithCards.keys.first().isClosed
        viewModelScope.launch {

            setState { copy(isShowDeleteAccountProgress = true) }

            val result = accountRepository.updateAccountDetails(
                accountNumber = accountNumber,
                isMajor = uiState.value.accountWithCards.keys.first().isMajor,
                isClosed = true,
                isAutoStatementEnabled = uiState.value.accountWithCards.keys.first().isAutoStatementEnabled
            )

            handleOnCloseDialogNetworkResult(result)
        }
    }

    private fun handleOnCloseDialogNetworkResult(result: Result<AccountFlags, RootError>) {
        when (result) {
            is Result.Success -> setState {
                copy(
                    isConfirmAccountCloseDialogActive = uiState.value.isConfirmAccountCloseDialogActive.not(),
                    isShowDeleteAccountProgress = false
                )
            }

            is Result.Error -> setState {
                copy(
                    isError = uiState.value.isError.not(),
                    isShowDeleteAccountProgress = false
                )
            }
        }
    }

    private fun onCloseConfirmDialog() {
        setState {
            copy(
                isConfirmAccountCloseDialogActive =
                    uiState.value.isConfirmAccountCloseDialogActive.not()
            )
        }

        sendEffect(AccountDetailsEffect.NavigateToMainPageScreen)
    }

    private fun onCloseErrorDialog() {
        setState { copy(isError = uiState.value.isError.not()) }
        sendEffect(AccountDetailsEffect.OnNavigateBackButton)
    }

    private fun makeAccountMajor() {
        toggleMakeAccountMajorDialog()
        setState { copy(loadingState = LoadingState.Loading) }
        viewModelScope.launch {
            val result = makeAccountMajorUseCase.invoke(
                account = uiState.value.accountWithCards.keys.first(),
                isMajor = true,
            )

            when (result) {
                is Result.Error -> {
                    setState { copy(loadingState = LoadingState.OnError) }
                }

                is Result.Success -> {
                    setState { copy(loadingState = LoadingState.OnSuccess) }
                    toggleMakeAccountMajorNotification()
                }
            }
        }
    }

    private fun toggleMakeAccountMajorDialog() {
        setState { copy(isMakeAccountMajorDialogActive = uiState.value.isMakeAccountMajorDialogActive.not()) }
    }

    private fun toggleMakeAccountMajorNotification() {
        setState {
            copy(
                isMakeAccountMajorSuccessNotificationActive =
                    uiState.value.isMakeAccountMajorSuccessNotificationActive.not()
            )
        }
    }
}
