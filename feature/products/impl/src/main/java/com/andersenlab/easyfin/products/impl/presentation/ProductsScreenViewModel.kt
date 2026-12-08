package com.andersenlab.easyfin.products.impl.presentation

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.account.api.domain.usecase.GetAccountWithCardsUseCase
import com.andersenlab.easyfin.core.domain.model.LoadingState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import timber.log.Timber

@HiltViewModel
internal class ProductsScreenViewModel @Inject constructor(
    private val getAccountWithCardsUseCase: GetAccountWithCardsUseCase,
) : BaseViewModel<ProductsScreenState, ProductsScreenEvent, ProductsScreenEffect>() {

    override fun produceInitialState(): ProductsScreenState = ProductsScreenState()

    override fun handleEvent(event: ProductsScreenEvent, state: ProductsScreenState) {
        when (event) {
            is ProductsScreenEvent.OnCreateAccountClick -> {
                sendEffect(ProductsScreenEffect.NavigateToCreateAccountScreen)
            }

            is ProductsScreenEvent.OnAccountCardClick -> {
                sendEffect(
                    ProductsScreenEffect.NavigateToAccountDetailsScreen(event.accountNumber)
                )
            }

            is ProductsScreenEvent.OnProductsNavTabClick -> {
                setState { copy(selectedTabIndex = event.index) }
            }

            is ProductsScreenEvent.OnLoadAccounts -> {
                fetchAccountsWithCards()
            }

            is ProductsScreenEvent.OnDismissErrorDialog -> sendEffect(ProductsScreenEffect.NavigateToLoginScreen)
        }
    }

    private fun fetchAccountsWithCards() {
        viewModelScope.launch {
            when (val result = getAccountWithCardsUseCase.invoke()) {
                is Result.Success -> {
                    setState {
                        copy(
                            accounts = result.data.filter { it.key.isClosed.not() },
                            loadingState = LoadingState.OnSuccess
                        )
                    }
                }

                is Result.Error -> {
                    when (result.error) {
                        NetworkError.VALIDATION_FAILED -> Timber.d(" Invalid account number format")
                        NetworkError.DATA_NOT_FOUND -> Timber.d("No cards found for the given account number")
                        else -> Timber.d("Unknown error")
                    }
                    setState { copy(loadingState = LoadingState.OnError) }
                }
            }
        }
    }
}
