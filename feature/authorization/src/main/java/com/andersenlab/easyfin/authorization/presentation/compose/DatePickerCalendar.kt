package com.andersenlab.easyfin.authorization.presentation.compose

import android.content.Context
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.delete
import androidx.fragment.app.FragmentActivity
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.core.DateFormat
import com.google.android.material.datepicker.MaterialDatePicker
import java.util.Date

fun getDatePickerCalendar(
    context: Context,
    selectedDateState: TextFieldState,
    onDateUpdated: (String) -> Unit,
) {
    val fragmentManager = (context as? FragmentActivity)?.supportFragmentManager

    val datePicker = MaterialDatePicker.Builder.datePicker()
        .setTitleText(context.getString(R.string.signup_date_picker_select_date))
        .setTheme(R.style.CustomDatePickerDialog)
        .build()

    fragmentManager?.let { fm ->
        datePicker.show(fm, datePicker.toString())
    }

    datePicker.addOnPositiveButtonClickListener { selection ->
        val sdf = DateFormat().dateFormat
        val formattedDate = sdf.format(Date(selection))

        selectedDateState.edit {
            delete(0, selectedDateState.text.length)
            append(text = formattedDate)
        }

        onDateUpdated(formattedDate)
    }
}
