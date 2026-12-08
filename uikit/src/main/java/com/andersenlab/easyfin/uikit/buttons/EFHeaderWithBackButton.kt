package com.andersenlab.easyfin.uikit.buttons

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andersenlab.easyfin.uikit.theme.h4HeadlineMediumTextStyle

@Composable
fun EFHeaderWithBackButton(
    onClick: (() -> Unit),
    title: String,
    modifier: Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        EFBackButton(modifier = modifier, onClick = onClick)

        Text(
            text = title,
            fontSize = 18.sp,
            style = h4HeadlineMediumTextStyle,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun Preview() {
    EFHeaderWithBackButton({}, "Title", Modifier)
}
