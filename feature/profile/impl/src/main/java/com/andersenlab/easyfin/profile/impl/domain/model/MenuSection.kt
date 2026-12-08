package com.andersenlab.easyfin.profile.impl.domain.model

import androidx.annotation.StringRes

data class MenuSection(
    @StringRes val titleRes: Int,
    val items: List<MenuItem>
)
