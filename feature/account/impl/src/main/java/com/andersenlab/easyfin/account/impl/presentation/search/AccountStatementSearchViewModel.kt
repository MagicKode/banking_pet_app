package com.andersenlab.easyfin.account.impl.presentation.search

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.account.impl.domain.repository.AccountFilterSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
internal class AccountStatementSearchViewModel @Inject constructor(
    private val accountFilterSessionRepository: AccountFilterSessionRepository
) :
    BaseViewModel<AccountStatementSearchState, AccountStatementSearchEvent, AccountStatementSearchEffect>() {

    // ToDo remove when implementing BE for transaction data

    val baseList = accountFilterSessionRepository.getAccountFilter().transactionsList
    override fun produceInitialState(): AccountStatementSearchState {
        return AccountStatementSearchState(
            searchQuery = "",
        )
    }

    init {
        handleEvent(AccountStatementSearchEvent.OnLoadPage)
    }

    override fun handleEvent(event: AccountStatementSearchEvent, state: AccountStatementSearchState) {
        when (event) {
            is AccountStatementSearchEvent.SearchQueryChanged -> {
                val query = event.query.trim()
                val regex = Regex("^[A-Za-z0-9'\"\\- ]{1,50}$")
                val queryAsNumber = query.toDoubleOrNull()
                val filtered = if (query.isBlank()) {
                    baseList
                } else {
                    baseList.filter { txn ->
                        val matchesCounterparty = txn.name.contains(query, ignoreCase = true) &&
                            query.length in 1..50 &&
                            regex.matches(query)

                        val matchesAmount = queryAsNumber != null &&
                            txn.amount.toString().contains(query)

                        val matchesPurpose = txn.category.name.contains(query, ignoreCase = true)

                        matchesCounterparty || matchesAmount || matchesPurpose
                    }
                }

                setState {
                    copy(
                        searchQuery = event.query,
                        filteredTransactions = filtered
                    )
                }
            }

            AccountStatementSearchEvent.BackClicked -> {
                sendEffect(AccountStatementSearchEffect.NavigateBack)
            }

            AccountStatementSearchEvent.GenerateClicked -> {
                // ToDo Replace with actual backend request to generate account statement once API is available
                setState { copy(isLoading = true) }

                viewModelScope.launch {
                    delay(2000)

                    val isSuccess = Random.nextBoolean()

                    setState { copy(isLoading = false) }

                    if (!isSuccess) {
                        sendEffect(AccountStatementSearchEffect.ShowGenerationError)
                    }
                }
            }

            is AccountStatementSearchEvent.OnLoadPage -> {
                setState {
                    copy(
                        filteredTransactions = baseList,
                        filterChipsList = listOf(
                            accountFilterSessionRepository.getAccountFilter().transactionType.name,
                            accountFilterSessionRepository.getAccountFilter().transactionDate,
                            accountFilterSessionRepository.getAccountFilter().transactionAmount,
                            accountFilterSessionRepository.getAccountFilter().transactionSortDirection,
                        ),
                    )
                }
            }

            is AccountStatementSearchEvent.FromFilterChipsListDelete -> {
                val newList = uiState.value.filterChipsList.filter {
                    it != event.filterName
                }
                setState {
                    copy(
                        filterChipsList = newList
                    )
                }
            }
        }
    }
}
