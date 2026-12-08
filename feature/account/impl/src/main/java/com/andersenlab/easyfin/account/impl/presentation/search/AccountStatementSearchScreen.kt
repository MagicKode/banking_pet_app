package com.andersenlab.easyfin.account.impl.presentation.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.transaction.api.presentation.compose.LastTransactionsComponent
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.other_elements.CircularLoader
import com.andersenlab.easyfin.uikit.systemelements.EFErrorSnackbar
import com.andersenlab.easyfin.uikit.theme.EasyFinColors
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AccountStatementSearchScreen(
    onNavigateBack: () -> Unit,
) {
    val viewModel: AccountStatementSearchViewModel = hiltViewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val eventEmitter = viewModel::handleEvent
    // ToDo Replace mockFilters with actual selected filters passed from the Filter screen once implemented

    LaunchedEffect(Unit) {
        viewModel.effectsFlow.collect { effect ->
            when (effect) {
                AccountStatementSearchEffect.NavigateBack -> onNavigateBack()
                AccountStatementSearchEffect.ShowGenerationError -> {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar(
                            context.getString(R.string.search_account_statement_error)
                        )
                    }
                }
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 64.dp)
            ) {
                SnackbarHost(hostState = snackbarHostState) { data: SnackbarData ->
                    EFErrorSnackbar(message = data.visuals.message)
                }
            }
        },
        containerColor = mainPageBackground
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(mainPageBackground)
                    .padding(end = 16.dp, start = 16.dp, bottom = 16.dp)
            ) {

                EFHeaderWithBackButton(
                    onClick = {
                        viewModel.handleEvent(AccountStatementSearchEvent.BackClicked)
                    },
                    title = stringResource(R.string.new_account_statement_header),
                    modifier = Modifier.padding(vertical = 16.dp),
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = {
                        viewModel.handleEvent(AccountStatementSearchEvent.SearchQueryChanged(it))
                    },
                    placeholder = {
                        Text(
                            stringResource(R.string.search_account_statement_search),
                            color = EasyFinColors.accentGraySecondary
                        )
                    },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_search),
                            contentDescription = null,
                            tint = EasyFinColors.accentGrayPrimary
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(50.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = EasyFinColors.accentGrayLight,
                        unfocusedContainerColor = EasyFinColors.accentGrayLight,
                        disabledContainerColor = EasyFinColors.accentGrayLight,
                        focusedIndicatorColor = EasyFinColors.transparent,
                        unfocusedIndicatorColor = EasyFinColors.transparent,
                        disabledIndicatorColor = EasyFinColors.transparent,
                        focusedTextColor = EasyFinColors.neutralBlack,
                        unfocusedTextColor = EasyFinColors.neutralBlack,
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    state.filterChipsList.forEach { filter ->
                        FilterChip(
                            text = filter.toString(),
                            onRemove = {
                                eventEmitter.invoke(
                                    AccountStatementSearchEvent.FromFilterChipsListDelete(
                                        filter.toString()
                                    )
                                )
                            }
                        )
                    }
                    // todo logic of new transactions list after removing chips.
                }

                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(EasyFinColors.neutralWhite)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    LastTransactionsComponent(transactionItems = state.filteredTransactions)
                }

                Spacer(modifier = Modifier.height(16.dp))

                EFPrimaryButton(
                    buttonText = stringResource(R.string.search_account_statement_button),
                    isEnabled = true,
                    onClick = {
                        viewModel.handleEvent(AccountStatementSearchEvent.GenerateClicked)
                    },
                )
            }

            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(EasyFinColors.neutralBlackAlpha40),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularLoader()
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.search_account_statement_generating),
                            style = s2SubtitleTextStyle,
                            color = EasyFinColors.neutralWhite
                        )
                    }
                }
            }
        }
    }
}
