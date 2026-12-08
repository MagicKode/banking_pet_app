package com.andersenlab.easyfin.account.api.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accountBackground
import com.andersenlab.easyfin.uikit.theme.Gradients
import com.andersenlab.easyfin.uikit.theme.tagMediumTextStyle
import java.math.BigDecimal

@Composable
fun EFMyAccountDetails(
    account: Account,
    cards: List<Card> = emptyList(),
    onAccountCardClick: (String) -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(accountBackground)
            .clickable { onAccountCardClick(account.accountNumber) }
            .padding(vertical = 16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            EFMyAccountsInfo(
                balance = account.balance.toString(),
                currency = account.currency,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                modifier = Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // TODO delete hardcode card holder name when BE will be updated
                items(cards) { card ->
                    EFCardComponent(
                        card = card,
                        cardHolderName = "John Doe"
                    )
                }
            }
        }
    }
}

@Composable
private fun EFBankCardDigits(
    bankCardDigits: List<String>,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        bankCardDigits.forEachIndexed { index, bankCardDigits ->

            val gradient = when (index % 5) {
                0 -> Gradients.Box0
                1 -> Gradients.Box1
                2 -> Gradients.Box2
                3 -> Gradients.Box3
                4 -> Gradients.Box4
                else -> Gradients.Box0
            }

            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(32.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(gradient)
            ) {
                Text(
                    text = bankCardDigits,
                    color = Color.White,
                    style = tagMediumTextStyle,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(top = 12.dp, start = 6.dp, bottom = 4.dp)
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun EFMyAccountDetailsPreview() {
    EFMyAccountDetails(
        account = Account(
            clientId = "C12345",
            accountNumber = "US123",
            balance = BigDecimal(1200.50),
            remainingCountOfCards = 2,
            isClosed = false,
            isMajor = false,
            isAutoStatementEnabled = false,
            currency = Currency.USD,
            bic = "fjjfjff",
        )
    )
}
