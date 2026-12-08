package com.andersenlab.easyfin.mainpage.presentation.mainpage

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.account.api.domain.usecase.GetAccountWithCardsUseCase
import com.andersenlab.easyfin.core.domain.model.LoadingState
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError.NetworkError
import com.andersenlab.easyfin.mainpage.presentation.mainpage.state.MainPageEffect
import com.andersenlab.easyfin.mainpage.presentation.mainpage.state.MainPageEvent
import com.andersenlab.easyfin.mainpage.presentation.mainpage.state.MainPageState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
internal class MainPageViewModel @Inject constructor(
    private val getAccountWithCardsUseCase: GetAccountWithCardsUseCase,
//    private val nbpRepository: NbpRepository,
) : BaseViewModel<MainPageState, MainPageEvent, MainPageEffect>() {

    override fun produceInitialState(): MainPageState = MainPageState()

    override fun handleEvent(event: MainPageEvent, state: MainPageState) {
        when (event) {
            is MainPageEvent.OnLoadAccounts -> fetchAccountsWithCards()

//            is MainPageEvent.OnLoadExchangeRates -> fetchExchangeRates()

            is MainPageEvent.OnLoadTemplates -> {}
            is MainPageEvent.OnLoadLastTransaction -> {}
            is MainPageEvent.OnNotificationClick -> {
                sendEffect(MainPageEffect.NavigateToNotificationScreen)
            }

            is MainPageEvent.OnChatClick -> {
                sendEffect(MainPageEffect.NavigateToChatScreen)
            }

            is MainPageEvent.OnProfileClick -> {
                sendEffect(MainPageEffect.NavigateToProfileScreen)
            }

            is MainPageEvent.OnCreateAccountClick -> {
                sendEffect(MainPageEffect.NavigateToCreateAccountScreen)
            }

            is MainPageEvent.OnSeeAllTemplatesClick -> {
                sendEffect(MainPageEffect.NavigateToTemplatesDetailsScreen)
            }

            is MainPageEvent.OnAccountClick -> {
                sendEffect(MainPageEffect.NavigateToAccountDetailsScreen(event.accountNumber))
            }

            is MainPageEvent.OnDismissErrorDialog -> {
                sendEffect(MainPageEffect.NavigateToLogoutScreen)
            }
        }
    }

    private fun fetchAccountsWithCards() {
        viewModelScope.launch {
            when (val result = getAccountWithCardsUseCase.invoke()) {
                is Result.Success -> {
                    setState {
                        copy(
                            accountsWithCards = result.data.filter { it.key.isClosed.not() },
                            loadingState = LoadingState.OnSuccess,
                        )
                    }
                }

                is Result.Error -> {
                    when (result.error) {
                        NetworkError.VALIDATION_FAILED -> Timber.d(" Invalid account number format")
                        NetworkError.DATA_NOT_FOUND -> Timber.d("No cards found for the given account number")
                        else -> Timber.d("Unknown error")
                    }
                    setState {
                        copy(
                            loadingState = LoadingState.OnError,
                        )
                    }
                }
            }
        }
    }

    // Temporary is not used in App
    /*
        private fun fetchExchangeRates() {
            viewModelScope.launch {
                val result = nbpRepository.getCurrencyExchangeRate()
                when (result) {
                    is Result.Success -> {
                        setState { copy(currencyRate = result.data) }
                    }

                    is Result.Error -> {
                        when (result.error) {
                            NetworkError.DATA_NOT_FOUND -> Timber.d("No exchange rates found")
                            else -> Timber.d("Unknown error")
                        }
                    }
                }
            }
        }
     */
}
