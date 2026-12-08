package com.andersenlab.easyfin.account.api.presentation

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun EmptyStateMessage(@StringRes messageResId: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(id = messageResId),
            style = s2SubtitleTextStyle,
            color = accentGraySecondary
        )
    }
}
