package com.andersenlab.easyfin.uikit.other_elements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite

@Composable
fun EFTopBar(
    onProfileClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onChatClick: () -> Unit
) {

    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top,
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
    ) {
        IconButton(
            onClick = { onNotificationClick() },
            modifier = Modifier.background(neutralWhite, shape = CircleShape)
        ) {
            Icon(
                painter = painterResource(R.drawable.bell),
                contentDescription = "Notification",
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        IconButton(
            onClick = { onChatClick() },
            modifier = Modifier.background(neutralWhite, shape = CircleShape)
        ) {
            Icon(
                painter = painterResource(R.drawable.forum),
                contentDescription = "Chat",
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        IconButton(
            onClick = { onProfileClick() },
            modifier = Modifier.background(neutralWhite, shape = CircleShape)
        ) {
            Icon(
                painter = painterResource(R.drawable.account_circle),
                contentDescription = "Profile",
            )
        }
    }
}
