package com.andersenlab.easyfin.uikit.inputs.menus.shared

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight2
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.s2SubtitleTextStyle

@Composable
internal fun EFDropdownListItem(
    text: String,
    isSelected: Boolean,
    onItemSelect: () -> Unit,
    hasCheckBox: Boolean = false,
    leadingIconResource: Int? = null,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(if (isSelected) accentGrayExtraLight2 else neutralWhite)
            .clickable(
                onClick = onItemSelect,
                onClickLabel = if (isSelected) {
                    stringResource(R.string.deselect_item, text)
                } else {
                    stringResource(R.string.select_item, text)
                }
            )
            .width(TextFieldDefaults.MinWidth)
            .heightIn(min = 48.dp)
    ) {
        leadingIconResource?.let {
            Icon(
                painter = painterResource(leadingIconResource),
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
        }

        val leadingIconSize = if (leadingIconResource != null) 32.dp else 0.dp
        val checkBoxSize = if (hasCheckBox) 32.dp else 0.dp

        Text(
            text = text,
            style = if (isSelected) s2SubtitleTextStyle else body2TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .width(TextFieldDefaults.MinWidth - leadingIconSize - checkBoxSize)
                .padding(if (leadingIconResource == null) 16.dp else 0.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        if (hasCheckBox) {
                Icon(
                    painter = painterResource(if (isSelected) R.drawable.check_mark_small else R.drawable.check_mark),
                    contentDescription = null,
                    tint = accentGraySecondary,
                    modifier = Modifier
                        .requiredSize(32.dp)
                        .padding(end = 16.dp)
                )
        }
    }
}

data class EFDropdownListItemClass(
    val text: String,
    val isSelected: Boolean = false,
    val leadingIconResource: Int? = null,
    val hasCheckBox: Boolean = false
)
