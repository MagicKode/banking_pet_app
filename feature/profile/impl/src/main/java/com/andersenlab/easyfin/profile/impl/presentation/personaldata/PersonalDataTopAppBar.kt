package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.h4HeadlineSemiBoldTextStyle

@Composable
internal fun PersonalDataTopAppBar(onBackClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(mainPageBackground)
            .padding(horizontal = 8.dp)
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null
            )
        }
        Text(
            text = stringResource(R.string.personal_data),
            style = h4HeadlineSemiBoldTextStyle,
            modifier = Modifier.padding(start = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun UserMenuTopAppBarPreview() {
    PersonalDataTopAppBar(onBackClick = {})
}
