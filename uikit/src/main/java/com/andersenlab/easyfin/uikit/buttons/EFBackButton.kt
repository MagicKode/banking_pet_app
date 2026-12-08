package com.andersenlab.easyfin.uikit.buttons

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite

@Composable
fun EFBackButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    isWhite: Boolean = false,

    ) {
    Box {
        IconButton(
            onClick = onClick,
            modifier = modifier
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back_black),
                contentDescription = stringResource(R.string.go_back),
                tint = if (isWhite) neutralWhite else neutralBlack,
            )
        }
    }
}
