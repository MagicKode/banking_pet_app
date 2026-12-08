package com.andersenlab.easyfin.transaction.impl.presentation.utils

import android.annotation.SuppressLint

object TransactionAmountFormatter {
    @SuppressLint("DefaultLocale")
    fun formatAmount(amount: Double, currency: String?): String {
        return buildString {
            if (amount > 0) append("+")
            append(String.format("%.2f", amount))
            if (!currency.isNullOrBlank()) {
                append(" ")
                append(currency)
            }
        }
    }
}
