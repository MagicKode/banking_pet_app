package com.andersenlab.easyfin.card.api.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.card.api.domain.model.CardStatus
import com.andersenlab.easyfin.card.api.domain.model.CardType
import com.andersenlab.easyfin.card.api.domain.model.PaymentSystem
import com.andersenlab.easyfin.card.api.presentation.utils.toIconRes
import com.andersenlab.easyfin.uikit.theme.Gradients
import com.andersenlab.easyfin.uikit.theme.captionTextStyle
import com.andersenlab.easyfin.uikit.theme.helpTextStyle
import com.andersenlab.easyfin.uikit.theme.overlineTextStyle
import com.andersenlab.easyfin.uikit.R as UiKit
import com.andersenlab.easyfin.uikit.theme.EasyFinColors as ColorKit

@Composable
internal fun CardDetails(card: Card, paymentSystem: PaymentSystem) {

    val gradient = Gradients.Box0

    val paddings = 32.dp
    val cardWidth = LocalConfiguration.current.screenWidthDp.dp - paddings

    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .width(cardWidth)
            .height(80.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .padding(12.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxSize()
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color.White.copy(alpha = 0.3f),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = card.cardType.stringValue,
                                color = ColorKit.accentGrayExtraLight,
                                style = overlineTextStyle
                            )
                        }
                    }

                    Text(
                        text = card.expiryDate,
                        color = Color.White,
                        style = captionTextStyle
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = card.lastFourDigits,
                            color = Color.White,
                            style = helpTextStyle
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(
                            painter = painterResource(UiKit.drawable.ic_card_copy),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    when (paymentSystem) {
                        PaymentSystem.VISA -> {
                            // TODO in progress
                            Icon(
                                painter = painterResource(PaymentSystem.VISA.toIconRes()),
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        PaymentSystem.MASTERCARD -> {
                            Icon(
                                painter = painterResource(PaymentSystem.MASTERCARD.toIconRes()),
                                contentDescription = null,
                                tint = Color.Unspecified,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview
private fun PreviewCardDetails() {
    CardDetails(
        card = Card(
            cardType = CardType.VIRTUAL,
            cardStatus = CardStatus.ACTIVE,
            paymentSystem = PaymentSystem.VISA,
            lastFourDigits = "•••• 8965",
            expiryDate = "04/28"
        ),
        paymentSystem = PaymentSystem.VISA
    )
}
