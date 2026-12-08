package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import com.andersenlab.easyfin.profile.impl.domain.model.MenuSection

internal data class UserMenuState(
    val menuSections: List<MenuSection> = emptyList()
)
