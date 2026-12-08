package com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
fun BackButton(
    isWhite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box {
        IconButton(
            onClick = onClick,
            modifier = modifier
                .offset(x = (-16).dp)
        ) {
            Icon(
                painter = painterResource(UiKitR.drawable.ic_arrow_back_black),
                contentDescription = stringResource(R.string.go_back),
                tint = if (isWhite) neutralWhite else neutralBlack,
            )
        }
    }
}
