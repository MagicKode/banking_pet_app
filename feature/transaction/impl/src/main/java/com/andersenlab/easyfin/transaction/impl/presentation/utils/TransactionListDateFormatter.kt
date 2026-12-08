package com.andersenlab.easyfin.transaction.impl.presentation.utils

import android.icu.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object TransactionListDateFormatter {
    fun formatRelativeDate(
        timestamp: Long,
    ): String = SimpleDateFormat("MMMM d, yyyy", Locale.getDefault()).format(Date(timestamp))

    fun formatTime(timestamp: Long): String {
        return SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date(timestamp))
    }
}
