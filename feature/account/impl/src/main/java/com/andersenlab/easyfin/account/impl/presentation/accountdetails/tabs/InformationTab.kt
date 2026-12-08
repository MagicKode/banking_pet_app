package com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.api.R
import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.model.Currency
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle
import com.andersenlab.easyfin.uikit.theme.tagMediumTextStyle
import java.math.BigDecimal

@Composable
internal fun InformationTab(account: Account, showSnackbar: (String, Boolean) -> Unit) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = EasyFinColors.neutralWhite)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = stringResource(R.string.accounts_information), style = s1SubtitleTextStyle)

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {

                item {
                    InfoItem(
                        title = stringResource(R.string.account_holder_s_name),
                        value = account.clientId, // Replace with real holder name if available
                        isCopy = true,
                        showSnackbar = showSnackbar
                    )
                }

                // TODO delete after design updating
                item {
                    InfoItem(
                        title = stringResource(R.string.open_date),
                        value = "no data"
                    )
                }

                item {
                    InfoItem(
                        title = stringResource(R.string.account_number),
                        value = account.accountNumber,
                        isCopy = true,
                        showSnackbar = showSnackbar
                    )
                }

                item {
                    InfoItem(
                        title = stringResource(R.string.balance),
                        value = "${account.balance} ${account.currency}"
                    )
                }

                item {
                    InfoItem(
                        title = stringResource(R.string.contract_number),
                        value = ""
                    )
                }

                item {
                    InfoItem(
                        title = stringResource(R.string.bic),
                        value = account.bic
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoItem(
    title: String,
    value: String,
    isCopy: Boolean = false,
    showSnackbar: ((String, Boolean) -> Unit)? = null
) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.padding(vertical = 6.dp)) {
            Text(text = title, style = tagMediumTextStyle)
            Text(
                text = value,
                style = body2TextStyle,
                color = EasyFinColors.accentGrayPrimary
            )
        }
        if (isCopy && showSnackbar != null) {
            Spacer(modifier = Modifier.weight(1f))
            IconCopy(text = value, showSnackbar = showSnackbar)
        }
    }
    HorizontalDivider(thickness = 1.dp, color = EasyFinColors.accentGrayExtraLight)
}

@Composable
private fun IconCopy(text: String, showSnackbar: (String, Boolean) -> Unit) {
    val clipboardManager = LocalClipboardManager.current

    val copiedSuccessText = stringResource(R.string.the_data_are_copied_to_clipboard)
    val copiedErrorText = stringResource(R.string.something_went_wrong_the_data_are_not_copied)

    Column {
        IconButton(onClick = {
            clipboardManager.setText(AnnotatedString(text = text))
            val copied = clipboardManager.getText()?.text == text

            if (copied) {
                showSnackbar(copiedSuccessText, true)
            } else {
                showSnackbar(copiedErrorText, false)
            }
        }) {
            Icon(
                painter = painterResource(com.andersenlab.easyfin.uikit.R.drawable.copy),
                contentDescription = "",
                modifier = Modifier.padding(end = 8.dp),
                tint = EasyFinColors.accentGraySecondary
            )
        }
    }
}

@Composable
@Preview
private fun InformationTabPreview() {
    InformationTab(
        account = Account(
            clientId = "93958022-b413-4f5a-97b7-c1b0715dff64",
            accountNumber = "US1234567890",
            balance = BigDecimal(1000.0),
            remainingCountOfCards = 5,
            isClosed = false,
            isMajor = false,
            isAutoStatementEnabled = false,
            currency = Currency.USD,
            bic = "EASYPLWWXXX"
        ),
        showSnackbar = { _, _ ->
        }
    )
}
