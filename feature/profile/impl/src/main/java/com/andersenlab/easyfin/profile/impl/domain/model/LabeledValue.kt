package com.andersenlab.easyfin.profile.impl.domain.model

data class LabeledValue(
    val labelRes: Int,
    val value: String,
    val iconRes: Int? = null,
)
