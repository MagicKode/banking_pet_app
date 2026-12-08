package com.andersenlab.easyfin.mainpage.domain.model

internal data class Account(
    val balance: String,
    val accountName: String,
    val bankCardDigits: List<String>,
)
