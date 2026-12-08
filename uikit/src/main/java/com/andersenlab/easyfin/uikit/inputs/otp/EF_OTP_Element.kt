package com.andersenlab.easyfin.uikit.inputs.otp

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.text.isDigitsOnly
import com.andersenlab.easyfin.uikit.theme.h1HeadlineBoldTextStyle

@Composable
fun EF_OTP_Element(
    borderColor: Color = accentGrayTetriary,
    onValueChange: (String) -> Unit
) {
    var digit by rememberSaveable { mutableStateOf("") }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .padding(4.dp)
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(6.dp)
            )
            .padding(8.dp)
            .width(28.dp)
    ) {
        BasicTextField(
            value = digit,
            onValueChange = { newValue ->
                if (newValue.isDigitsOnly()) digit = newValue.take(1)
                onValueChange(digit)
            },
            textStyle = h1HeadlineBoldTextStyle.copy(
                fontSize = (36 / LocalDensity.current.fontScale).sp
            ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            singleLine = true,
            modifier = Modifier
                .padding(start = 2.dp)
                .width(24.dp)
        )
    }
}
