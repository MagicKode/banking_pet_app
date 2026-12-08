package com.andersenlab.easyfin.account.impl.presentation.accountdetails.tabs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.account.api.R
import com.andersenlab.easyfin.account.impl.presentation.accountdetails.AccountDetailsEvent
import com.andersenlab.easyfin.uikit.other_elements.NavigationItem
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle

@Composable
internal fun SettingsTab(
    eventEmitter: (AccountDetailsEvent) -> Unit,
) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState())
    ) {

        SettingsContent(
            eventEmitter = eventEmitter
        )

        Spacer(modifier = Modifier.padding(16.dp))

        CloseAnAccount(eventEmitter = eventEmitter)
    }
}

@Composable
private fun SettingsContent(
    eventEmitter: (AccountDetailsEvent) -> Unit,
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = EasyFinColors.neutralWhite)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = stringResource(R.string.settings), style = h3HeadlineMediumTextStyle)
        }

        Column {
            NavigationItem(
                title = stringResource(R.string.set_up_notifications),
                onItemClick = {}, // TODO in task, related to setting up notifications
            )
            NavigationItem(
                title = stringResource(R.string.make_an_account_a_major_one),
                onItemClick = { eventEmitter.invoke(AccountDetailsEvent.ToggleMakeAccountMajorDialog) }
            )
            NavigationItem(
                title = stringResource(R.string.account_statement),
                onItemClick = { eventEmitter.invoke(AccountDetailsEvent.OnClickAccountStatementTab) },
            )
        }
    }
}

@Composable
private fun CloseAnAccount(eventEmitter: (AccountDetailsEvent) -> Unit) { // TODO change to UIState in RML-1319
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clickable {
                eventEmitter.invoke(
                    AccountDetailsEvent.OnOpenAccountDialog
                )
            }, // TODO change to UIState in RML-1319
        colors = CardDefaults.cardColors(containerColor = EasyFinColors.neutralWhite)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.close_an_account),
                style = body2TextStyle,
                color = EasyFinColors.systemError,
            )
        }
    }
}

@Composable
@Preview
private fun SettingsTabPreview() {
    SettingsTab(
        eventEmitter = {}
    )
}
