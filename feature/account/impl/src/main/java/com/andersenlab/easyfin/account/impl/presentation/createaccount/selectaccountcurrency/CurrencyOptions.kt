package com.andersenlab.easyfin.account.impl.presentation.createaccount.selectaccountcurrency

import androidx.annotation.StringRes
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.uikit.R as UiKitR

internal enum class CurrencyOptions(@StringRes val title: Int) {
    USD(UiKitR.string.usd),
    EUR(UiKitR.string.eur);

    fun mapToCurrency(): Currency {
        return when (this) {
            USD -> Currency.USD
            EUR -> Currency.EUR
        }
    }
}
