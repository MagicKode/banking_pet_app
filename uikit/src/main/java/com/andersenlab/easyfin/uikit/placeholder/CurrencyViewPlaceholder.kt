package com.andersenlab.easyfin.uikit.placeholder

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary

@Composable
fun CurrencyIconPlaceholder(
    size: Dp = 24.dp,
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(accentGraySecondary),
        contentAlignment = Alignment.Center
    ) {

        Box(
            modifier = Modifier
                .width(size / 2)
                .height(size / 2)
                .clip(CircleShape)
                .background(accentGrayPrimary, RoundedCornerShape(2.dp))
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun CurrencyIconPlaceholderPreview() {
    CurrencyIconPlaceholder()
}
