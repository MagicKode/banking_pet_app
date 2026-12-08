package com.andersenlab.easyfin.uikit.playbook

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PlaybookPage(
    modeState: Int,
    mode: Int,
    text: String,
    onClick: (Int) -> Unit,
    content: @Composable () -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(vertical = 16.dp)
            .fillMaxWidth()
            .background(Color.White)
            .border(1.dp, accentGraySecondary, RoundedCornerShape(32.dp))
    ) {
        TextButton(
            onClick = { onClick(mode) },
            modifier = Modifier
                .width(TextFieldDefaults.MinWidth)
        ) { Text(text) }

        if (modeState == mode) {
            content()

            Spacer(
                modifier = Modifier.height(16.dp)
            )
        }
    }
}
