package com.andersenlab.easyfin.authorization.presentation.compose

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinTheme
import com.andersenlab.easyfin.uikit.theme.body1TextStyle

@Composable
internal fun ScreenLock(context: Context, formattedTime: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = context.getString(R.string.authorization_lock_timer_info),
                style = body1TextStyle,
                color = neutralBlack,
                textAlign = TextAlign.Center
            )

            Text(
                text = formattedTime,
                style = body1TextStyle,
                color = neutralBlack,
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun ScreenLockPreview() {
    EasyFinTheme {
        ScreenLock(
            context = LocalContext.current,
            formattedTime = "00:30"
        )
    }
}
