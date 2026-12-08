package com.andersenlab.easyfin.transaction.api.presentation.compose.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.andersenlab.easyfin.transaction.api.R
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import com.andersenlab.easyfin.transaction.api.domain.model.getCategoryBackgroundColor
import com.andersenlab.easyfin.transaction.impl.presentation.utils.TransactionAmountFormatter
import com.andersenlab.easyfin.transaction.impl.presentation.utils.TransactionListDateFormatter
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemSuccess
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.body3TextStyle
import com.andersenlab.easyfin.uikit.theme.captionSmallTextStyle
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle

@Composable
internal fun TransactionItem(
    transactionItem: Transaction,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(getCategoryBackgroundColor(transactionItem.category)),
            contentAlignment = Alignment.Center
        ) {

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    // TODO replace with iconURl after BE creation
                    .data(transactionItem.iconRes)
                    .decoderFactory(SvgDecoder.Factory())
                    .error(
                        R.drawable.failed_transaction_temporary_placeholder
                    ) // todo: replace with an actual icon for failed request
                    .fallback(R.drawable.failed_transaction_temporary_placeholder)
                    .build(),
                contentDescription = stringResource(R.string.main_page_transaction_image),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(24.dp)
            )
        }

        Column(
            modifier = modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = modifier.fillMaxWidth()
            ) {

                Text(
                    text = transactionItem.name,
                    style = s1SubtitleTextStyle,
                )

                Text(
                    text = TransactionAmountFormatter.formatAmount(
                        transactionItem.amount,
                        transactionItem.currency
                    ),
                    style = body2TextStyle,
                    color = if (transactionItem.amount > 0) systemSuccess else neutralBlack,
                )
            }
            Text(
                text = transactionItem.description,
                style = captionSmallTextStyle,
                color = accentGrayPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = modifier.padding(vertical = 4.dp)
            )

            Text(
                text = TransactionListDateFormatter.formatTime(transactionItem.timestamp),
                style = body3TextStyle,
                color = accentGrayPrimary,
            )
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                thickness = 1.dp,
                color = accentGrayLight
            )
        }
    }
}
