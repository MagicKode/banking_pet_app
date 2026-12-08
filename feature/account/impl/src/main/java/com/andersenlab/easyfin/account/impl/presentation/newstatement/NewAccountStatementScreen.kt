package com.andersenlab.easyfin.account.impl.presentation.newstatement

import ObserveEffects
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.transaction.api.presentation.compose.components.TransactionsByDate
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle

@Composable
internal fun NewAccountStatementScreen(
    navigateBack: () -> Unit,
    navigateOnFilter: () -> Unit,
) {
    val viewModel: NewAccountStatementViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            NewAccountStatementEffect.NavigateBack -> navigateBack()
            NewAccountStatementEffect.NavigateOnFilter -> navigateOnFilter()
        }
    }

    NewAccountStatementContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@Composable
private fun NewAccountStatementContent(
    uiState: NewAccountStatementState,
    eventEmitter: (NewAccountStatementEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {

        EFHeaderWithBackButton(
            onClick = { eventEmitter.invoke(NewAccountStatementEvent.OnNavigateBackButton) },
            title = stringResource(R.string.new_account_statement_header),
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(neutralWhite)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.new_account_statement_last_transactions),
                style = s1SubtitleTextStyle,
                modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
            )

            TransactionsByDate(transactionItems = uiState.transactionsList)
        }
        Spacer(modifier = Modifier.weight(1f))

        EFPrimaryButton(
            buttonText = stringResource(R.string.new_account_statement_filter),
            isEnabled = true,
            onClick = { eventEmitter.invoke(NewAccountStatementEvent.OnFilterButton) },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NewAccountStatementScreenPreview() {
    NewAccountStatementScreen(
        navigateBack = {},
        navigateOnFilter = {},
    )
}
