package com.andersenlab.easyfin.account.impl.presentation.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun FilterChip(text: String, onRemove: () -> Unit) {
    Surface(
        color = EasyFinColors.accentGrayLight,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text = text,
                style = s2SubtitleTextStyle
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
                painter = painterResource(R.drawable.close_small),
                contentDescription = null,
                tint = EasyFinColors.accentGrayPrimary,
                modifier = Modifier.size(8.dp).clickable { onRemove() }
            )
        }
    }
}
