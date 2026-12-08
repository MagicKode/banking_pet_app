package com.andersenlab.easyfin.account.api.presentation.utils

fun maskCardNumber(lastFourDigits: String, mask: String = "****"): String {
    return "$mask $lastFourDigits"
}
