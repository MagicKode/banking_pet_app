package com.andersenlab.easyfin.mainpage.presentation.utilities

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Formats a timestamp into a readable date string.
 *
 * @param timestamp The timestamp in milliseconds.
 * @param pattern The date format pattern (e.g., "MMM dd, yyyy HH:mm").
 * @return Formatted date string.
 */
internal fun formatDate(timestamp: Long, pattern: String = "MMM dd, yyyy HH:mm"): String {
    val date = Date(timestamp)
    val formatter = SimpleDateFormat(pattern, Locale.getDefault())
    return formatter.format(date)
}
