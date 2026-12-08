package com.andersenlab.easyfin.uikit.playbook

import android.util.Log
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.andersenlab.easyfin.uikit.inputs.EFDateInput
import com.andersenlab.easyfin.uikit.inputs.otp.EF_OTP_Group
import com.andersenlab.easyfin.uikit.other_elements.getDatePickerCalendar

@Composable
fun OtherInputs(
    isError: Boolean,
    onDateUpdated: (String) -> Unit
) {
    val dateInputState = rememberTextFieldState()
    val context = LocalContext.current

    EFDateInput(
        state = dateInputState,
        onClickDatePickerButton = {
            getDatePickerCalendar(
                context = context,
                selectedDateState = dateInputState,
                onDateUpdated = onDateUpdated
            )
        },
        label = "Date",
        placeholder = "Enter date",
        supportingText = "Date hints",
        isError = isError,
    )

    EF_OTP_Group(
        size = 4,
        getOTPText = { Log.d("mytag", "OTP text: $it") },
        isError = isError
    )
}
