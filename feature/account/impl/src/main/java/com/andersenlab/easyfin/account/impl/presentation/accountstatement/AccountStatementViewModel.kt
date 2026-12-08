package com.andersenlab.easyfin.account.impl.presentation.accountstatement

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.account.api.domain.usecase.UpdateAccountUseCase
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
internal class AccountStatementViewModel @Inject constructor(
    private val accountRepository: AccountRepository,
    private val updateAccountUseCase: UpdateAccountUseCase
) : BaseViewModel<AccountStatementState, AccountStatementEvent, AccountStatementEffect>() {

    override fun produceInitialState(): AccountStatementState = AccountStatementState()

    override fun handleEvent(event: AccountStatementEvent, state: AccountStatementState) {
        when (event) {
            is AccountStatementEvent.OnLoadAccount -> fetchAccountDetails(event.accountNumber)

            is AccountStatementEvent.OnToggle -> handleOnToggle(event.value, event.account)

            is AccountStatementEvent.OnDismissErrorDialog -> {
                setState { copy(isShowErrorDialog = false) }
                sendEffect(AccountStatementEffect.NavigateBack)
            }

            is AccountStatementEvent.OnCloseActivatedDialog -> setState { copy(isShowActivatedDialog = false) }

            is AccountStatementEvent.OnCloseDeactivatedDialog -> setState { copy(isShowDeactivatedDialog = false) }

            is AccountStatementEvent.OnNavigateBackButton -> sendEffect(AccountStatementEffect.NavigateBack)
            is AccountStatementEvent.OnGenerateNewStatementClick -> {
                sendEffect(AccountStatementEffect.NavigateToGenerateNewStatement)
            }
        }
    }

    private fun handleOnToggle(onToggleValue: Boolean, account: Account) {
        viewModelScope.launch {
            val result = updateAccountUseCase.invoke(isAutoStatementEnabled = onToggleValue, account = account)

            when (result) {
                is Result.Success -> {
                    setState {
                        copy(
                            accountState = AccountUiState.Success(result.data),
                            isChecked = onToggleValue,
                            isShowActivatedDialog = onToggleValue,
                            isShowDeactivatedDialog = onToggleValue.not()
                        )
                    }
                }

                is Result.Error -> {
                    setState { copy(isShowErrorDialog = true) }
                    Timber.d("Failed to update data")
                }
            }
        }
    }

    private fun fetchAccountDetails(accountNumber: String) {
        viewModelScope.launch {

            setState { copy(accountState = AccountUiState.Loading) }

            val result = accountRepository.getAccountDetailsByAccountNumber(accountNumber)

            when (result) {
                is Result.Success -> setState {
                    copy(
                        accountState = AccountUiState.Success(result.data),
                        isChecked = result.data.isAutoStatementEnabled
                    )
                }

                is Result.Error -> handleFetchAccountDetailsError(result.error)
            }
        }
    }

    private fun handleFetchAccountDetailsError(error: RootError) {
        handleAccountNetworkError(error)
        setState {
            copy(
                accountState = AccountUiState.Error,
                isShowErrorDialog = true
            )
        }
    }

    private fun handleAccountNetworkError(error: RootError) {
        when (error) {
            is NetworkError.DATA_NOT_FOUND -> Timber.d("Account details not found")
            else -> Timber.d("Unknown error")
        }
    }
}
