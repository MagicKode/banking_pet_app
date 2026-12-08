package com.andersenlab.easyfin.mainpage.presentation.model

import androidx.annotation.DrawableRes

data class TemplateItem(
    val id: Int,
    @DrawableRes val iconResId: Int,
    val label: String
)
