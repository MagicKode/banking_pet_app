package com.andersenlab.easyfin.account.api.presentation.component

import androidx.compose.foundation.Image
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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.api.R
import com.andersenlab.easyfin.account.api.presentation.utils.maskCardNumber
import com.andersenlab.easyfin.uikit.R as UIKitR
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.card.api.domain.model.CardStatus
import com.andersenlab.easyfin.card.api.domain.model.CardType
import com.andersenlab.easyfin.card.api.domain.model.PaymentSystem
import com.andersenlab.easyfin.card.api.presentation.utils.toIconRes
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.captionSmallTextStyle
import com.andersenlab.easyfin.uikit.theme.h4HeadlineSemiBoldTextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
fun EFCardComponent(
    modifier: Modifier = Modifier,
    card: Card,
    cardHolderName: String = "",
) {
    Box(
        modifier = modifier
            .width(244.dp)
            .height(158.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {

        Image(
            painter = painterResource(id = UIKitR.drawable.card_background),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )

        CardContent(card, cardHolderName)
    }
}

@Composable
private fun CardContent(
    card: Card,
    cardHolderName: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        CardTitle(card)

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = maskCardNumber(card.lastFourDigits),
            style = h4HeadlineSemiBoldTextStyle,
            color = neutralWhite
        )

        Spacer(modifier = Modifier.height(24.dp))

        CardDataInfo(cardHolderName, card)
    }
}

@Composable
private fun CardTitle(card: Card) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.app_name_logo),
            style = h4HeadlineSemiBoldTextStyle,
            color = neutralWhite
        )

        when (card.paymentSystem) {
            PaymentSystem.VISA -> {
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

@Composable
private fun CardDataInfo(
    cardHolderName: String,
    card: Card
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = stringResource(R.string.card_component_card_holder_name),
                style = captionSmallTextStyle,
                color = neutralWhite
            )

            Text(
                text = cardHolderName,
                style = s2SubtitleTextStyle,
                color = neutralWhite
            )
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = stringResource(R.string.card_component_expired_date),
                style = captionSmallTextStyle,
                color = neutralWhite
            )

            Text(
                text = card.expiryDate,
                style = s2SubtitleTextStyle,
                color = neutralWhite
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun EFCardComponentPreview() {
    EFCardComponent(
        card = Card(
            cardType = CardType.PHYSICAL,
            cardStatus = CardStatus.ACTIVE,
            paymentSystem = PaymentSystem.VISA,
            lastFourDigits = "1234",
            expiryDate = "03/30",
        ),
        cardHolderName = "John Doe"
    )
}
