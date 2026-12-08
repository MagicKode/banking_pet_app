package com.andersenlab.easyfin.uikit.other_elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.overlineTextStyle

@Composable
fun RowScope.DashboardBottomNavItem(
    titleResId: Int,
    iconResId: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    BottomNavigationItem(
        icon = {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .width(60.dp)
                    .height(32.dp)
                    .background(
                        color = if (isSelected) accentYellowPrimary else neutralWhite,
                        shape = CircleShape
                    )
            ) {
                Icon(
                    painter = painterResource(iconResId),
                    contentDescription = stringResource(titleResId),
                )
            }
        },
        selected = isSelected,
        selectedContentColor = neutralWhite,
        onClick = onClick,
        label = {
            Text(
                text = stringResource(titleResId),
                color = accentGrayPrimary,
                style = overlineTextStyle,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        modifier = Modifier.padding(vertical = 12.dp)
    )
}
