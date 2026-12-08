package com.andersenlab.easyfin.account.api.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.Gradients
import com.andersenlab.easyfin.uikit.theme.h4HeadlineSemiBoldTextStyle
import com.andersenlab.easyfin.uikit.R as UiKitR

@Composable
internal fun EFMyAccountsInfo(
    modifier: Modifier = Modifier,
    balance: String,
    currency: Currency = Currency.USD,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        EFMyAccountsCurrencyIcon()
        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = stringResource(id = UiKitR.string.balance_with_currency, balance, currency),
            style = h4HeadlineSemiBoldTextStyle,
            color = neutralBlack
        )
    }
}

@Composable
private fun EFMyAccountsCurrencyIcon() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(44.dp)
            .shadow(
                elevation = 2.dp,
                shape = CircleShape
            )
            .background(
                brush = Gradients.Box0,
                shape = CircleShape
            )
    ) {
        Icon(
            painter = painterResource(id = UiKitR.drawable.ic_currency_usd_icon),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
@Preview(showBackground = true)
private fun EFMyAccountsInfoPreview() {
    EFMyAccountsInfo(
        balance = "12345.00",
        currency = Currency.PLN
    )
}
