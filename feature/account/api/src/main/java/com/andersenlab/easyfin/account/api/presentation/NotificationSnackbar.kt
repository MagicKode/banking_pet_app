package com.andersenlab.easyfin.account.api.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.api.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
fun NotificationSnackbar(
    message: String,
    isSuccess: Boolean,
    modifier: Modifier = Modifier
) {
    val icon = if (isSuccess) {
        painterResource(UiKitR.drawable.ic_system_success)
    } else {
        painterResource(UiKitR.drawable.ic_system_error)
    }

    val iconTint = if (isSuccess) EasyFinColors.systemSuccess else EasyFinColors.systemError

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(EasyFinColors.snackbarColor)
            .padding(12.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = message,
            color = EasyFinColors.neutralWhite,
            style = body2TextStyle,
            modifier = Modifier.weight(1f),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Icon(
            painter = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
@Preview
private fun NotificationSnackbarPreview() {
    NotificationSnackbar(
        message = stringResource(R.string.something_went_wrong_the_data_are_not_copied),
        isSuccess = false
    )
}
