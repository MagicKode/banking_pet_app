package com.andersenlab.easyfin.uikit.inputs.sharedelements

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R

@Composable
fun EFClearButton(
    state: TextFieldState
) {
    if (state.text.isNotEmpty()) {
        IconButton(
            onClick = {
                state.edit {
                    delete(0, state.text.length)
                }
            },
            modifier = Modifier
                .requiredSize(48.dp)
                .offset(8.dp, 0.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.close),
                contentDescription = stringResource(R.string.clear_text),
                tint = accentGraySecondary
            )
        }
    }
}

@Composable
fun EFClearButton(
    state: TextFieldState,
    isActiveButton: MutableState<Boolean>,
) {
    if (state.text.isNotEmpty()) {
        IconButton(
            onClick = {
                state.edit {
                    delete(0, state.text.length)
                }
                isActiveButton.value = false
            },
            modifier = Modifier
                .requiredSize(48.dp)
                .offset(8.dp, 0.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.close),
                contentDescription = stringResource(R.string.clear_text),
                tint = accentGraySecondary
            )
        }
    }
}
