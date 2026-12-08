package com.andersenlab.easyfin.uikit.systemelements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun EFErrorSnackbar(message: String) {
    Row(
        modifier = Modifier
            .padding(12.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(EasyFinColors.snackbarColor)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = message,
            style = s2SubtitleTextStyle,
            color = EasyFinColors.neutralWhite,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.padding(end = 8.dp))
        Icon(
            painter = painterResource(id = R.drawable.ic_system_error),
            contentDescription = null,
            tint = EasyFinColors.systemError,
            modifier = Modifier.size(16.dp)
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun EFErrorSnackbarPreview() {
    EFErrorSnackbar(message = "Oops, something went wrong. The new statement hasn’t been created. Please try again.")
}
