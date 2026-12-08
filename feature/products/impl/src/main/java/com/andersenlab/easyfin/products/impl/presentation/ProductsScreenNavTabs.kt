package com.andersenlab.easyfin.products.impl.presentation

import androidx.annotation.StringRes
import com.andersenlab.easyfin.products.impl.R

internal enum class ProductsScreenNavTabs(@StringRes val titleRes: Int) {
    ACCOUNTS(R.string.products_screen_nav_tab_accounts),
    CARDS(R.string.products_screen_nav_tab_cards),
    DEPOSITS(R.string.products_screen_nav_tab_deposits),
    LOANS(R.string.products_screen_nav_tab_loans),
    INVESTMENTS(R.string.products_screen_nav_tab_investments)
}
