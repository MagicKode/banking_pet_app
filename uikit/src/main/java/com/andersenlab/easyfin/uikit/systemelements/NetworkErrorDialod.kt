package com.andersenlab.easyfin.uikit.systemelements

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.andersenlab.easyfin.uikit.R

@Composable
fun NetworkErrorDialog(
    onCloseDialog: () -> Unit,
) {

    EFNotificationDialog(
        titleText = stringResource(R.string.error_dialog_title),
        bodyText = stringResource(R.string.error_dialog_body),
        buttonText = stringResource(R.string.ok),
        onCloseDialog = onCloseDialog,
    )
}

@Composable
@Preview(showBackground = true)
private fun NetworkErrorDialogPreview() {
    NetworkErrorDialog(
        onCloseDialog = {}
    )
}
