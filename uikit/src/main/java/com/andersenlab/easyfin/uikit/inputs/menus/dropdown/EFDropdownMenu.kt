package com.andersenlab.easyfin.uikit.inputs.menus.dropdown

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.Modifier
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
 *  Use [EFDropdownMenuExternal] for custom external list implementation (e.g. Bottom Sheet) instead of this composable.
 *
 *  @param onItemSelect
 *  Usage example:
 *
 *    onItemSelect = { index ->
 *        for (i in itemsList.indices) {
 *            itemsList[i] = itemsList[i].copy(isSelected = false)
 *        }
 *        itemsList[index] = itemsList[index].copy(isSelected = true)
 *    },
 */
@Composable
fun EFDropdownMenu(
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
    val state = rememberTextFieldState(
        initialText = itemsList.find { it.isSelected }?.text ?: ""
    )
    val interactionSource = remember {
        EFDropdownInteractionSource(::onClickDropdown)
    }

    Column {
        EFBaseTextInput(
            state = state,
            label = label,
            placeholder = placeholder,
            supportingText = supportingText,
            isEnabled = isEnabled,
            isError = isError,
            isReadOnly = true,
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
            state = state
        )
    }
}
