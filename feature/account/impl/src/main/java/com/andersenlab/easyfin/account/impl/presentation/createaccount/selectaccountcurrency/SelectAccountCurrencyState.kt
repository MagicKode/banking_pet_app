package com.andersenlab.easyfin.account.impl.presentation.createaccount.selectaccountcurrency

import androidx.compose.runtime.Stable
import kotlin.enums.EnumEntries

@Stable
internal data class SelectAccountCurrencyState(
    val currencyOptions: EnumEntries<CurrencyOptions> = CurrencyOptions.entries,
    val selectedCurrency: CurrencyOptions? = null,
    val isContinueButtonEnabled: Boolean = false
)
