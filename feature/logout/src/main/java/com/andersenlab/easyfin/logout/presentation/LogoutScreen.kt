package com.andersenlab.easyfin.logout.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.andersenlab.easyfin.logout.R
import com.andersenlab.easyfin.logout.presentation.viewmodel.LogoutViewModel
import com.andersenlab.easyfin.uikit.other_elements.EFDialog

@Composable
fun LogoutScreen(
    onDecline: () -> Unit,
    onLogout: () -> Unit
) {
    val viewModel: LogoutViewModel = hiltViewModel()

    var isLoggingOut by remember { mutableStateOf(true) }

    if (isLoggingOut) {
        EFDialog(
            titleText = stringResource(R.string.log_out_title),
            bodyText = stringResource(R.string.log_out_body),
            buttonDeclineText = stringResource(R.string.log_out_cancel),
            onDecline = {
                isLoggingOut = false
                onDecline()
            },
            buttonAcceptText = stringResource(R.string.log_out_decline),
            onAccept = {
                isLoggingOut = false
                viewModel.logoutUser { }
                onLogout()
            }
        )
    }
}

@Preview
@Composable
fun PreviewLogout() {
    LogoutScreen(
        onDecline = { },
        onLogout = { }
    )
}
