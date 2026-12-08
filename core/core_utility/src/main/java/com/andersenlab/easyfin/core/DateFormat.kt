package com.andersenlab.easyfin.core

import java.text.SimpleDateFormat
import java.util.Locale

class DateFormat {
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    val shortDateFormat = SimpleDateFormat("MMM d", Locale.getDefault()) // Jan 31, Feb 1
}
