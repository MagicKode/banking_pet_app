package com.andersenlab.easyfin.account.api.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.api.R
import com.andersenlab.easyfin.uikit.other_elements.EFSwitch
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle

@Composable
fun MonthlyStatementComponent(
    isChecked: Boolean,
    onToggle: (Boolean) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(neutralWhite)
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.account_statement_receive_monthly_statement),
                style = s1SubtitleTextStyle,
                modifier = Modifier.weight(1f)
            )
            EFSwitch(
                isChecked = isChecked,
                onCheckedChange = onToggle
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.account_statement_receive_monthly_statement_description),
            style = body2TextStyle.copy(color = accentGrayPrimary)

        )
    }
}

@Composable
@Preview(showBackground = true)
private fun MonthlyStatementComponentPreview() {
    MonthlyStatementComponent(
        isChecked = true,
        onToggle = {}
    )
}
