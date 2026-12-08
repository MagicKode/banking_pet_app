package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons.AutoMirrored.Filled
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemError
import com.andersenlab.easyfin.uikit.theme.body1TextStyle

@Composable
internal fun SignOutCard(onClick: () -> Unit) {
    MenuCardContainer {
        Row(
            modifier = Modifier
                .clickable(onClick = onClick)
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_signout),
                contentDescription = null,
                tint = systemError
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = stringResource(R.string.sign_out),
                color = systemError,
                style = body1TextStyle,
                modifier = Modifier.weight(1f)
            )
            Icon(
                Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = systemError
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignOutCardPreview() {
    SignOutCard(onClick = {})
}
