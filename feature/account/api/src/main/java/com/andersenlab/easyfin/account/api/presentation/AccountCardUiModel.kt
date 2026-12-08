package com.andersenlab.easyfin.account.api.presentation

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Brush
import com.andersenlab.easyfin.uikit.theme.Gradients
import com.andersenlab.easyfin.account.api.R as ApiR
import com.andersenlab.easyfin.account.api.domain.model.Currency as DomainCurrency
import com.andersenlab.easyfin.uikit.R as UiKitR

sealed class AccountCardUiModel(
    @StringRes val title: Int,
    val backgroundGradient: Brush,
    val iconId: Int,
    open val currency: DomainCurrency?,
) {
    data object Current : AccountCardUiModel(
        title = ApiR.string.choose_account_type_current_account,
        backgroundGradient = Gradients.Box2,
        iconId = UiKitR.drawable.ic_currency_zl_icon,
        currency = DomainCurrency.PLN,
    )

    data class Currency(override val currency: DomainCurrency? = null) : AccountCardUiModel(
        title = when (currency) {
            DomainCurrency.USD -> UiKitR.string.usd
            DomainCurrency.EUR -> UiKitR.string.eur
            else -> ApiR.string.choose_account_type_current_account
        },
        backgroundGradient = when (currency) {
            DomainCurrency.EUR -> Gradients.Box1
            DomainCurrency.USD -> Gradients.Box0
            else -> Gradients.Box4
        },
        iconId = when (currency) {
            DomainCurrency.EUR -> UiKitR.drawable.ic_currency_eur_icon
            DomainCurrency.USD -> UiKitR.drawable.ic_currency_usd_icon
            else -> UiKitR.drawable.ic_fluent_money_icon
        },
        currency = currency,
    )

    companion object {
        val LIST_OF_ACCOUNT_TYPES = listOf(Current, Currency())
    }
}
