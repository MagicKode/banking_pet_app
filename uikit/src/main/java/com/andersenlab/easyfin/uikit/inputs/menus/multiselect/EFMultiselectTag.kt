package com.andersenlab.easyfin.uikit.inputs.menus.multiselect

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.theme.body2TextStyle

@Composable
internal fun EFMultiselectTag(
    text: String,
    isFilled: Boolean = true,
    onClick: () -> Unit,
    tagDescription: String = stringResource(R.string.click_tag, text),
    hasCloseButton: Boolean = true,
    onCloseButtonClick: () -> Unit = onClick,
    closeButtonDescription: String = stringResource(R.string.clear_tag, text),
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .padding(end = 4.dp)
            .border(
                width = 1.dp,
                color = if (isFilled) accentGrayExtraLight else accentGrayTetriary,
                shape = RoundedCornerShape(8.dp)
            )
            .background(
                color = if (isFilled) accentGrayExtraLight else neutralWhite,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
                onClickLabel = tagDescription
            )
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            style = body2TextStyle
        )

        if (hasCloseButton) {
            Icon(
                painter = painterResource(R.drawable.close),
                contentDescription = closeButtonDescription,
                tint = accentGrayPrimary,
                modifier = Modifier
                    .clickable { onCloseButtonClick() }
                    .padding(start = 8.dp)
            )
        }
    }
}
