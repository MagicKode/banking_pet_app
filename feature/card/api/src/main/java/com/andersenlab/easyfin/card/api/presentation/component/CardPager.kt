package com.andersenlab.easyfin.card.api.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.card.api.domain.model.CardStatus
import com.andersenlab.easyfin.card.api.domain.model.CardType
import com.andersenlab.easyfin.card.api.domain.model.PaymentSystem
import com.andersenlab.easyfin.card.api.presentation.CardDetails
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.other_elements.EFPageIndicator
import com.andersenlab.easyfin.uikit.other_elements.EmptyStateMessage
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhiteAlfa30

@Composable
fun CardPager(
    cards: List<Card>
) {
    AccountCardContent(cards)
}

@Composable
private fun AccountCardContent(cards: List<Card>) {
    when (cards.size) {
        0 -> EmptyStateMessage(R.string.no_data)

        1 -> CardDetails(
            card = cards.first(),
            // To change after fix Card model paymentSystem type from String to Enum
            paymentSystem = PaymentSystem.VISA
        )

        else -> {
            val pagerState = rememberPagerState { cards.size }

            Column {
                HorizontalPager(
                    state = pagerState,
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) { page ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.98f)
                    ) {
                        CardDetails(card = cards[page], paymentSystem = PaymentSystem.MASTERCARD)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                EFPageIndicator(
                    pageCount = pagerState.pageCount,
                    currentPage = pagerState.currentPage,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    activeColor = neutralWhite,
                    inactiveColor = neutralWhiteAlfa30,
                    circleSize = 8.dp,
                    circlePadding = 4.dp
                )
            }
        }
    }
}

@Composable
@Preview
private fun AccountCardPreview() {

    Column(modifier = Modifier.padding(24.dp)) {
        val cards = listOf(
            Card(
                cardType = CardType.VIRTUAL,
                expiryDate = "10/27",
                lastFourDigits = "•••• 1234",
                cardStatus = CardStatus.ACTIVE,
                paymentSystem = PaymentSystem.VISA
            ),
            Card(
                cardType = CardType.VIRTUAL,
                expiryDate = "12/26",
                lastFourDigits = "•••• 7890",
                cardStatus = CardStatus.ACTIVE,
                paymentSystem = PaymentSystem.VISA
            ),
            Card(
                cardType = CardType.VIRTUAL,
                expiryDate = "01/28",
                lastFourDigits = "•••• 6598",
                cardStatus = CardStatus.ACTIVE,
                paymentSystem = PaymentSystem.VISA
            )
        )
        CardPager(cards)
    }
}
