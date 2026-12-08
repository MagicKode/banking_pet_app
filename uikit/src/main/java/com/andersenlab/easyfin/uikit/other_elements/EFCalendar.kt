package com.andersenlab.easyfin.uikit.other_elements

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.stringResource
import com.andersenlab.easyfin.core.ComposableInDevelopment
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.buttonRegularTextStyle

/**
 * @param onSelectConfirm
 * This function allows to get selected date in milliseconds in the Long? format.
 *
 * Usage example:
 *
 *     { date ->
 *         println(date))
 *     }
 *
 * To convert Long? into String:
 *
 *     { date ->
 *         val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
 *         println(dateFormat.format(Date(date ?: 0)) ?: "No data")
 *     }
 *
 * (Use DateFormat() formatter class in CORE module if no customization needed)
 */
@OptIn(ExperimentalMaterial3Api::class)
@ComposableInDevelopment
@Composable
fun EFCalendar(
    onDismiss: () -> Unit,
    onSelectConfirm: (Long?) -> Unit,
    modifier: Modifier = Modifier.scale(0.9f)
) {
    val datePickerState = rememberDatePickerState()

    DatePickerDialog(
        onDismissRequest = onDismiss,
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text(
                    text = stringResource(R.string.cancel),
                    style = buttonRegularTextStyle,
                    color = accentYellowPrimary
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onSelectConfirm(datePickerState.selectedDateMillis)
                }
            ) {
                Text(
                    text = stringResource(R.string.ok),
                    style = buttonRegularTextStyle,
                    color = accentYellowPrimary
                )
            }
        },
        modifier = modifier
    ) {
        DatePicker(
            state = datePickerState,
            colors = DatePickerDefaults.colors(
                titleContentColor = accentGrayPrimary,
                navigationContentColor = accentGrayPrimary,
                selectedYearContainerColor = accentYellowPrimary,
                selectedDayContainerColor = accentYellowPrimary,
                todayDateBorderColor = accentYellowPrimary,
                todayContentColor = accentYellowPrimary,
                currentYearContentColor = accentYellowPrimary,
                dividerColor = accentGrayLight
            )
        )
    }
}
