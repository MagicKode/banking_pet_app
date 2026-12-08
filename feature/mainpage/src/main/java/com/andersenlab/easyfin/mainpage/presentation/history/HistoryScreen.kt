package com.andersenlab.easyfin.mainpage.presentation.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.andersenlab.easyfin.mainpage.R
import com.andersenlab.easyfin.uikit.theme.h1HeadlineBoldTextStyle

@Composable
internal fun HistoryScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.history),
            style = h1HeadlineBoldTextStyle
        )
        Text(
            text = stringResource(R.string.page_in_development)
        )
    }
}
