package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
internal fun InfoItem(
    label: Int,
    value: String,
    iconRes: Int? = null,
    iconSize: Dp = 26.dp,
) {
    val isLockIcon = iconRes != null && iconRes == R.drawable.ic_lock
    val valueColor = if (isLockIcon) accentGrayLight else Color.Unspecified
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Text(
            text = stringResource(label),
            style = s2SubtitleTextStyle,
            color = accentGrayPrimary
        )
        Row(
            modifier = Modifier
                .padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (iconRes != null && !isLockIcon) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(iconSize)
                        .padding(end = 8.dp),
                    tint = Color.Unspecified
                )
            }
            Text(
                text = value,
                style = body1TextStyle,
                color = valueColor,
                modifier = Modifier.weight(1f)
            )
            if (isLockIcon) {
                iconRes?.let { resId ->
                    Icon(
                        painter = painterResource(id = resId),
                        contentDescription = null,
                        modifier = Modifier
                            .size(iconSize)
                            .padding(end = 8.dp),
                        tint = Color.Unspecified
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InfoItemPreview() {
    InfoItem(
        label = R.string.phone_number,
        value = "+48 331 855 261",
        iconRes = R.drawable.ic_pl_flag
    )
}
