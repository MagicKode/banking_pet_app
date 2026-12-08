package com.andersenlab.easyfin.transaction.api.presentation.compose.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.transaction.impl.presentation.utils.TransactionListDateFormatter
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.captionTextStyle

@Composable
internal fun TransactionHeader(
    date: Long,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = TransactionListDateFormatter.formatRelativeDate(
                timestamp = date
            ),
            style = captionTextStyle,
            color = accentGrayPrimary,
        )
        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            thickness = 1.dp,
            color = accentGrayLight
        )
    }
}
