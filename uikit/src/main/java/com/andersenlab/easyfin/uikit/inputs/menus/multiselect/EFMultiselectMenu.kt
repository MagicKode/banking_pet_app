package com.andersenlab.easyfin.uikit.inputs.menus.multiselect

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFBaseTextInput
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownList
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownListItemClass
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownInteractionSource

/**
* @param onItemSelect
 * Usage example:
 *
 *    { itemsList[it] = itemsList[it].copy(isSelected = !itemsList[it].isSelected) }
 */
@Composable
fun EFMultiselectMenu(
    itemsList: List<EFDropdownListItemClass>,
    onItemSelect: (index: Int) -> Unit,
    label: String = "",
    placeholder: String = "",
    supportingText: String = "",
    isError: Boolean = false,
    isEnabled: Boolean = true,
    keyboardOptions: KeyboardOptions? = null,
    modifier: Modifier = Modifier
) {
    var isDropdownOpen by rememberSaveable { mutableStateOf(false) }
    fun onClickDropdown() {
        isDropdownOpen = !isDropdownOpen
    }
    val interactionSource = remember {
        EFDropdownInteractionSource(::onClickDropdown)
    }
    val noTagsSelected = itemsList.find { it.isSelected } == null

    Column {
        val state = rememberTextFieldState()
        EFBaseTextInput(
            state = state,
            label = label,
            placeholder = if (noTagsSelected) placeholder else "",
            supportingText = supportingText,
            isEnabled = isEnabled,
            isError = isError,
            isReadOnly = true,
            leadingIconContent = {
                Row(
                    modifier = Modifier
                        .width(if (noTagsSelected) 0.dp else (TextFieldDefaults.MinWidth - 32.dp))
                        .clipToBounds()
                        .wrapContentSize(
                            align = Alignment.CenterStart,
                            unbounded = true
                        )
                ) {
                    itemsList.forEachIndexed { index, item ->
                        if (item.isSelected) {
                            EFMultiselectTag(
                                text = item.text,
                                onClick = { onItemSelect(index) }
                            )
                        }
                    }
                }
            },
            trailingIconContent = {
                IconButton(
                    onClick = ::onClickDropdown,
                    modifier = Modifier
                        .requiredSize(48.dp)
                        .offset(8.dp, 0.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.arrow_drop_down),
                        contentDescription = if (isDropdownOpen) {
                            stringResource(R.string.close_menu)
                        } else {
                            stringResource(R.string.open_menu)
                        },
                        tint = accentGraySecondary,
                        modifier = Modifier.rotate(if (isDropdownOpen) 180f else 0f)
                    )
                }
            },
            keyboardOptions = keyboardOptions,
            interactionSource = interactionSource,
            modifier = modifier
                .width(TextFieldDefaults.MinWidth)
                .heightIn(min = 48.dp)
        )

        EFDropdownList(
            itemsList = itemsList,
            isOpened = isDropdownOpen,
            onDropdownClose = ::onClickDropdown,
            onItemSelect = onItemSelect,
            state = null,
            isMultiselect = true
        )
    }
}
