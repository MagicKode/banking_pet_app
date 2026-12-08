package com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import com.andersenlab.easyfin.transaction.api.presentation.compose.components.EmptyLongTransactions
import com.andersenlab.easyfin.transaction.api.presentation.compose.components.TransactionsByDate
import com.andersenlab.easyfin.transaction.api.presentation.getFakeTransactions
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle

@Composable
internal fun HistoryTab(
    transactionItems: List<Transaction>
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(12.dp))
            .background(neutralWhite),
        contentAlignment = Alignment.Center
    ) {

    if (transactionItems.isEmpty()) {
            EmptyLongTransactions()
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(neutralWhite)
                .padding(top = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = stringResource(R.string.history_tab_header),
                style = s1SubtitleTextStyle,
                modifier = Modifier.padding(start = 16.dp)
            )
            TransactionsByDate(transactionItems = transactionItems)
        }
    }
}
    }

@Composable
@Preview(showBackground = true, backgroundColor = 0xFF808080)
private fun HistoryPreview() {
    HistoryTab(transactionItems = getFakeTransactions())
}
