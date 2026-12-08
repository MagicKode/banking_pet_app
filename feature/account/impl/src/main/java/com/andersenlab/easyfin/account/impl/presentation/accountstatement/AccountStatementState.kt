package com.andersenlab.easyfin.account.impl.presentation.accountstatement
import androidx.compose.runtime.Stable

@Stable
internal data class AccountStatementState(
    val accountState: AccountUiState = AccountUiState.Loading,
    val isChecked: Boolean = false,
    val isShowErrorDialog: Boolean = false,
    val isShowActivatedDialog: Boolean = false,
    val isShowDeactivatedDialog: Boolean = false
)
