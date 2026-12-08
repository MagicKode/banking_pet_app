package com.andersenlab.easyfin.transaction.api.presentation.compose

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.transaction.api.R
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import com.andersenlab.easyfin.transaction.api.presentation.compose.components.EmptyShortTransactions
import com.andersenlab.easyfin.transaction.api.presentation.compose.components.TransactionsByDate
import com.andersenlab.easyfin.transaction.api.presentation.getFakeTransactions
import com.andersenlab.easyfin.uikit.theme.EasyFinTheme
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle

@Composable
fun LastTransactionsComponent(
    transactionItems: List<Transaction>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(12.dp))
            .background(neutralWhite)
    ) {
        Text(
            text = stringResource(R.string.main_page_last_transactions),
            style = s1SubtitleTextStyle,
            modifier = Modifier.padding(16.dp)
        )

        if (transactionItems.isEmpty()) {
            EmptyShortTransactions()
        } else {
            TransactionsByDate(transactionItems = transactionItems)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF808080)
@Composable
fun TransactionPreview() {
    EasyFinTheme {
        LastTransactionsComponent(
            transactionItems = getFakeTransactions()
        )
    }
}
