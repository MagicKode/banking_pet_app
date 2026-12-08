package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem

internal sealed interface UserMenuEffect {
    data class NavigateTo(val menuItem: MenuItem) : UserMenuEffect
    data object NavigateBack : UserMenuEffect
    data object SignOut : UserMenuEffect
}
