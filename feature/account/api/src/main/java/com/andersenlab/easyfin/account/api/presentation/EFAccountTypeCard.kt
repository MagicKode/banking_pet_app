package com.andersenlab.easyfin.account.api.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.h4HeadlineSemiBoldTextStyle

@Composable
fun EFAccountTypeCard(
    onAccountTypeCardClick: () -> Unit,
    accountType: AccountCardUiModel,
    isSelected: Boolean,
    isClickable: Boolean = true,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) accentGrayTetriary else accentGrayExtraLight)
            .clickable(
                enabled = isClickable,
                onClick = onAccountTypeCardClick,
                role = Role.Button
            )
            .padding(16.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(44.dp)
                .shadow(
                    elevation = 2.dp,
                    shape = CircleShape
                )
                .background(
                    brush = accountType.backgroundGradient,
                    shape = CircleShape
                )
        ) {
            Icon(
                painter = painterResource(id = accountType.iconId),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
        Text(
            text = stringResource(accountType.title),
            style = h4HeadlineSemiBoldTextStyle,
            modifier = Modifier.padding(start = 12.dp),
        )
    }
}

@Preview
@Composable
private fun EFAccountTypeCardPreview() {
    EFAccountTypeCard(
        onAccountTypeCardClick = {},
        accountType = AccountCardUiModel.Current,
        isSelected = false,
    )
}
