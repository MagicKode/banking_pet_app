package com.andersenlab.easyfin.mainpage.presentation.dashboard

import BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class DashboardViewModel @Inject constructor() : BaseViewModel<DashboardState, DashboardEvent, DashboardEffect>() {
    override fun produceInitialState(): DashboardState = DashboardState()

    override fun handleEvent(event: DashboardEvent, state: DashboardState) {
        when (event) {
            is DashboardEvent.ChangeBottomItem -> {
                setState { copy(selectedBottomNavItem = event.newTab) }
            }

            is DashboardEvent.NavigateToChooseAccountType -> {
                sendEffect(DashboardEffect.NavigateToChooseAccountType)
            }
            is DashboardEvent.NavigateToLogoutScreen -> {
                sendEffect(DashboardEffect.NavigateToLogoutScreen)
            }

            is DashboardEvent.NavigateToAccountStatement -> {
                sendEffect(DashboardEffect.NavigateToAccountStatement(event.accountNumber))
            }
            is DashboardEvent.NavigateToProfileScreen -> {
                sendEffect(DashboardEffect.NavigateToProfileScreen)
            }
        }
    }
}
