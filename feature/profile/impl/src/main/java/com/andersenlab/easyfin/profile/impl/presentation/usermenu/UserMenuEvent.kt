package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem

internal sealed interface UserMenuEvent {
    data class MenuItemClicked(val item: MenuItem) : UserMenuEvent
    data object SignOutClicked : UserMenuEvent
    data object BackClicked : UserMenuEvent
}
