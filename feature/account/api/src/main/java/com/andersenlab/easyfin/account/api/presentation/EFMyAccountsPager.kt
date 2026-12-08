package com.andersenlab.easyfin.account.api.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import com.andersenlab.easyfin.account.api.R
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.uikit.other_elements.EFPageIndicator
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import com.andersenlab.easyfin.uikit.theme.EasyFinTheme
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle
import com.andersenlab.easyfin.uikit.theme.tagMediumTextStyle
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.account.api.presentation.component.EFMyAccountDetails
import com.andersenlab.easyfin.card.api.domain.model.CardStatus
import com.andersenlab.easyfin.card.api.domain.model.CardType
import com.andersenlab.easyfin.card.api.domain.model.PaymentSystem
import java.math.BigDecimal

@Composable
fun EFMyAccountsPager(
    modifier: Modifier = Modifier,
    title: String,
    clickableText: String,
    accounts: Map<Account, List<Card>>,
    accountsListViewType: AccountsListViewType = AccountsListViewType.COLLAPSED_IN_ROW_WITH_PAGER,
    onClickableTextClick: () -> Unit,
    onAccountCardClick: (String) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(neutralWhite)
            .padding(12.dp)
    ) {
        EFMyAccountsHeader(
            title = title,
            clickableText = clickableText,
            onClickableTextClick = onClickableTextClick
        )
        Spacer(modifier = Modifier.height(24.dp))

        EFMyAccountsContent(
            accounts = accounts,
            accountsListViewType = accountsListViewType,
            onAccountCardClick = onAccountCardClick
        )
    }
}

@Composable
private fun EFMyAccountsContent(
    accounts: Map<Account, List<Card>>,
    accountsListViewType: AccountsListViewType,
    onAccountCardClick: (String) -> Unit
) {
    when (accounts.size) {
        0 -> EmptyStateMessage(R.string.no_accounts_yet)

        1 -> {
            val account = accounts.keys.first()
            EFMyAccountDetails(
                account = account,
                cards = accounts[account] ?: emptyList(),
                onAccountCardClick = onAccountCardClick
            )
        }

        else -> {
            when (accountsListViewType) {
                AccountsListViewType.EXPANDED_IN_COLUMN -> {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.verticalScroll(rememberScrollState())
                    ) {
                        accounts.keys.forEachIndexed { index, account ->
                            EFMyAccountDetails(
                                account = account,
                                cards = accounts[account] ?: emptyList(),
                                onAccountCardClick = onAccountCardClick,
                            )
                        }
                    }
                }

                AccountsListViewType.COLLAPSED_IN_ROW_WITH_PAGER -> {
                    val pagerState = rememberPagerState(
                        initialPage = accounts.keys.indexOfFirst { it.isMajor }.coerceAtLeast(0),
                        pageCount = { accounts.size }
                    )

                    Column {
                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier.fillMaxWidth()
                        ) { page ->
                            val account = accounts.keys.toList()[page]
                            EFMyAccountDetails(
                                account = account,
                                cards = accounts[account] ?: emptyList(),
                                onAccountCardClick = onAccountCardClick,
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        EFPageIndicator(
                            pageCount = pagerState.pageCount,
                            currentPage = pagerState.currentPage,
                            modifier = Modifier.align(Alignment.CenterHorizontally),
                            activeColor = neutralBlack,
                            inactiveColor = accentGraySecondary,
                            circleSize = 8.dp,
                            circlePadding = 4.dp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EFMyAccountsHeader(
    title: String,
    clickableText: String,
    onClickableTextClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = s1SubtitleTextStyle,
        )
        Text(
            text = clickableText,
            style = tagMediumTextStyle,
            color = systemLink,
            modifier = Modifier.clickable { onClickableTextClick() }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EFMyAccountsComponentPreview() {
    EasyFinTheme {
        EFMyAccountsPager(
            title = stringResource(R.string.my_accounts),
            clickableText = stringResource(R.string.create_an_account),
            accounts = mapOf(
                Account(
                    balance = BigDecimal(24657.08),
                    accountNumber = "Account name",
                    bic = "",
                    clientId = "",
                    currency = Currency.USD,
                    remainingCountOfCards = 0,
                    isClosed = false,
                    isMajor = false,
                    isAutoStatementEnabled = false
                ) to listOf(
                    Card(
                        cardType = CardType.PHYSICAL,
                        cardStatus = CardStatus.ACTIVE,
                        paymentSystem = PaymentSystem.VISA,
                        lastFourDigits = "7346",
                        expiryDate = ""
                    )
                )
            ),
            onClickableTextClick = { },
            modifier = Modifier
        )
    }
}
