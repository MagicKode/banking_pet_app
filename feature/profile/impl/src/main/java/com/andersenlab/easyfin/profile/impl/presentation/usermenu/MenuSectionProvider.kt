package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.profile.impl.domain.model.MenuSection
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem.CHANGE_PASSWORD
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem.GENERAL_INFORMATION
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem.PERSONAL_DATA
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem.CHANGE_PASSCODE
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem.FAQ

internal fun provideMenuSections(): List<MenuSection> = listOf(
    MenuSection(
        titleRes = R.string.profile_and_security,
        items = listOf(
            PERSONAL_DATA,
            CHANGE_PASSWORD,
            CHANGE_PASSCODE
        )
    ),
    MenuSection(
        titleRes = R.string.banking,
        items = listOf(
            GENERAL_INFORMATION,
            FAQ
        )
    )
)
