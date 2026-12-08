package com.andersenlab.easyfin.account.api.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.placeholder.CurrencyIconPlaceholder
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary

@Composable
fun EFMyAccountDetailsPlaceholder() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(accentGrayExtraLight),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(
            modifier = Modifier
                .padding(start = 16.dp)
        ) {

            CurrencyIconPlaceholder()

            Box(
                modifier = Modifier
                    .height(20.dp)
                    .fillMaxWidth(0.6f)
                    .align(Alignment.CenterVertically)
                    .padding(start = 12.dp)
                    .background(accentGraySecondary, RoundedCornerShape(4.dp))

            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun EFMyAccountDetailsPlaceholderPreview() {
    EFMyAccountDetailsPlaceholder()
}
