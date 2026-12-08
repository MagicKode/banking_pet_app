package com.andersenlab.easyfin.uikit.other_elements

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.buttons.EFBackButton
import com.andersenlab.easyfin.uikit.theme.h4HeadlineMediumTextStyle

@Composable
fun EFTopAppBar(
    modifier: Modifier = Modifier,
    title: String = "",
    onClickBack: (() -> Unit),
    onClickAttach: (() -> Unit)? = null,
    onClickCalendar: (() -> Unit)? = null,
    onClickMenu: (() -> Unit)? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        EFBackButton(modifier = modifier, onClick = onClickBack)

        Text(
            text = title,
            fontSize = 18.sp,
            style = h4HeadlineMediumTextStyle,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        onClickAttach?.let {
            IconButton(
                onClick = onClickAttach
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.attach),
                    contentDescription = stringResource(R.string.attach_file),
                )
            }
        }

        onClickCalendar?.let {
            IconButton(
                onClick = onClickCalendar
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.state_layer),
                    contentDescription = stringResource(
                        R.string.choose_date
                    ), // change if it won't fit future functionality
                )
            }
        }

        onClickMenu?.let {
            IconButton(
                onClick = onClickMenu
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.more),
                    contentDescription = stringResource(R.string.show_more),
                )
            }
        }
    }
}

@Preview(widthDp = 400, showBackground = true)
@Composable
private fun TopAppBarPreview() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(top = 8.dp)
    ) {
        EFTopAppBar(
            title = "Title",
            onClickBack = { },
            onClickAttach = { },
            onClickCalendar = { },
            onClickMenu = { }
        )

        EFTopAppBar(
            onClickBack = { }
        )
    }
}
