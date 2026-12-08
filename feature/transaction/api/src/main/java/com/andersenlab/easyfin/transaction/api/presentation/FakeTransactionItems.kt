package com.andersenlab.easyfin.transaction.api.presentation

import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import com.andersenlab.easyfin.transaction.api.domain.model.TransactionCategory
import java.util.Calendar
import com.andersenlab.easyfin.uikit.R as UIKitR

fun getFakeTransactions(): List<Transaction> {
    val calendar = Calendar.getInstance()
    val currentTime = calendar.timeInMillis

    val yesterdayTime = Calendar.getInstance().apply {
        add(Calendar.DAY_OF_YEAR, -1)
    }.timeInMillis

    val lastWeekTime = Calendar.getInstance().apply {
        add(Calendar.DAY_OF_YEAR, -6)
    }.timeInMillis

    val lastMonth = Calendar.getInstance().apply {
        set(Calendar.DAY_OF_MONTH, 1)
    }.timeInMillis

    val specificDate = Calendar.getInstance().apply {
        set(Calendar.YEAR, 2023)
        set(Calendar.MONTH, Calendar.AUGUST)
        set(Calendar.DAY_OF_MONTH, 18)
        set(Calendar.HOUR_OF_DAY, 3)
        set(Calendar.MINUTE, 48)
        set(Calendar.SECOND, 33)
    }.timeInMillis

    return listOf(
        Transaction(
            id = 1,
            name = "Spotify",
            amount = -48.98,
            currency = "PLN",
            timestamp = currentTime,
            description = "SUBSCRIPTION – Monthly Premium Plan",
            iconRes = UIKitR.drawable.ic_transaction_music,
            category = TransactionCategory.MUSIC
        ),
        Transaction(
            id = 2,
            name = "Uber",
            amount = -28.34,
            currency = "PLN",
            timestamp = specificDate,
            description = "Trip ID 94531, Via dei Fornari 34, St., Road",
            iconRes = UIKitR.drawable.ic_transaction_transport,
            category = TransactionCategory.TRANSPORT
        ),
        Transaction(
            id = 3,
            name = "www.dominospizza.pl",
            amount = -75.00,
            currency = "PLN",
            timestamp = yesterdayTime,
            description = "ORDER - #2345, Warsaw, Senatorska, 40",
            iconRes = UIKitR.drawable.ic_transaction_food,
            category = TransactionCategory.FOOD
        ),
        Transaction(
            id = 4,
            name = "Money transfer",
            amount = +230.00,
            currency = "PLN",
            timestamp = lastWeekTime,
            description = "Transfer from Anna K. Visa *3448",
            iconRes = UIKitR.drawable.ic_transaction_money_transfer,
            category = TransactionCategory.MONEY_TRANSFER
        ),

        Transaction(
            id = 5,
            name = "MoneyBack",
            amount = +200.00,
            currency = "PLN",
            timestamp = lastMonth,
            description = "Received from DutyFree, Warsaw, Visa *8334",
            iconRes = UIKitR.drawable.ic_transaction_money_transfer,
            category = TransactionCategory.MONEY_TRANSFER
        ),
    )
}
