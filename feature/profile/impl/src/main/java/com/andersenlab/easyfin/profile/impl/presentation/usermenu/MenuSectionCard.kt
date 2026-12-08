package com.andersenlab.easyfin.profile.impl.presentation.usermenu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.profile.impl.R
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem.CHANGE_PASSWORD
import com.andersenlab.easyfin.profile.impl.domain.model.MenuItem.PERSONAL_DATA
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h4HeadlineSemiBoldTextStyle

@Composable
internal fun MenuCard(
    titleRes: Int,
    items: List<MenuItem>,
    onItemClick: (MenuItem) -> Unit
) {
    MenuCardContainer {
        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(
                text = stringResource(titleRes),
                modifier = Modifier.padding(16.dp),
                style = h4HeadlineSemiBoldTextStyle
            )
            items.forEach { item ->
                MenuItemRow(item = item, onClick = onItemClick)
            }
        }
    }
}

@Composable
private fun MenuItemRow(item: MenuItem, onClick: (MenuItem) -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(item) }
            .padding(all = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = item.iconRes),
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            modifier = Modifier.weight(1f),
            text = stringResource(id = item.titleRes),
            style = body1TextStyle
        )
        Icon(
            Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MenuSectionCardPreview() {
    MenuCard(
        titleRes = R.string.profile_and_security,
        items = listOf(
            PERSONAL_DATA,
            CHANGE_PASSWORD
        ),
        onItemClick = {}
    )
}
