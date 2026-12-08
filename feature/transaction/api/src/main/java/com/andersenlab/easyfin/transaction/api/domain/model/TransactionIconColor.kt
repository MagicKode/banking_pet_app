package com.andersenlab.easyfin.transaction.api.domain.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.andersenlab.easyfin.uikit.theme.EasyFinColors

@Composable
fun getCategoryBackgroundColor(category: TransactionCategory): Color {
    return when (category) {
        TransactionCategory.MUSIC -> EasyFinColors.greenTransactionIcon
        TransactionCategory.TRANSPORT -> EasyFinColors.greyTransactionIcon
        TransactionCategory.FOOD -> EasyFinColors.yellowTransactionIcon
        TransactionCategory.MONEY_TRANSFER -> EasyFinColors.blueTransactionIcon
        TransactionCategory.PHONE -> EasyFinColors.pinkTransactionIcon
        TransactionCategory.OTHER -> EasyFinColors.accentGrayLight
    }
}
