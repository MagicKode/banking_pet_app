package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class UserMenuViewModel @Inject constructor() :
    BaseViewModel<UserMenuState, UserMenuEvent, UserMenuEffect>() {

    override fun produceInitialState(): UserMenuState {
        return UserMenuState(menuSections = provideMenuSections())
    }

    override fun handleEvent(event: UserMenuEvent, state: UserMenuState) {
        when (event) {
            is UserMenuEvent.MenuItemClicked -> {
                sendEffect(UserMenuEffect.NavigateTo(event.item))
            }
            is UserMenuEvent.SignOutClicked -> {
                sendEffect(UserMenuEffect.SignOut)
            }
            is UserMenuEvent.BackClicked -> {
                sendEffect(UserMenuEffect.NavigateBack)
            }
        }
    }
}
