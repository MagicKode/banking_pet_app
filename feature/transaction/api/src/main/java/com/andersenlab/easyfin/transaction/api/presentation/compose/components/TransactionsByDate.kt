package com.andersenlab.easyfin.transaction.api.presentation.compose.components

import android.icu.util.Calendar
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction

@Composable
fun TransactionsByDate(
    transactionItems: List<Transaction>
) {
    val groupedTransactions = transactionItems.groupBy { transaction ->
        Calendar.getInstance().apply {
            timeInMillis = transaction.timestamp
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }.toMutableMap()

    LazyColumn(
        modifier = Modifier
            .wrapContentHeight()
            .heightIn(max = 580.dp)

    ) {
        groupedTransactions.forEach { (date, transactionsForDate) ->
            item {
                TransactionHeader(date = date)
            }

            items(transactionsForDate) { transaction ->
                TransactionItem(transactionItem = transaction)
            }
        }
    }
}
