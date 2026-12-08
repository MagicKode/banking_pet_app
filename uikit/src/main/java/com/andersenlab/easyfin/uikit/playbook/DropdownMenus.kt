package com.andersenlab.easyfin.uikit.playbook

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.delete
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.uikit.R
import com.andersenlab.easyfin.uikit.inputs.menus.dropdown.EFDropdownMenu
import com.andersenlab.easyfin.uikit.inputs.menus.dropdown.EFDropdownMenuExternal
import com.andersenlab.easyfin.uikit.inputs.menus.multiselect.EFMultiselectMenu
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownListItem
import com.andersenlab.easyfin.uikit.inputs.menus.shared.EFDropdownListItemClass

@Composable
fun DropdownMenus(
    isError: Boolean,
) {
    val menuList = remember {
        mutableStateListOf(
            EFDropdownListItemClass("First"),
            EFDropdownListItemClass("Second"),
            EFDropdownListItemClass("Third"),
            EFDropdownListItemClass("Fourth"),
            EFDropdownListItemClass("Fifth"),
        )
    }

    EFMultiselectMenu(
        itemsList = menuList,
        onItemSelect = {
            menuList[it] = menuList[it].copy(isSelected = !menuList[it].isSelected)
        },
        label = "Multiselect menu",
        placeholder = "Choose options",
        supportingText = "Hints",
        isError = isError
    )

    val list = remember {
        mutableStateListOf(
            EFDropdownListItemClass("First", false, R.drawable.calendar),
            EFDropdownListItemClass("Second", false, R.drawable.calendar),
            EFDropdownListItemClass("Third", false, R.drawable.search),
            EFDropdownListItemClass("Fourth", false, R.drawable.visibility_off),
            EFDropdownListItemClass("Fifth", false, R.drawable.visibility),
        )
    }

    EFDropdownMenu(
        itemsList = list,
        onItemSelect = { index ->
            for (i in list.indices) list[i] = list[i].copy(isSelected = false)
            list[index] = list[index].copy(isSelected = true)
        },
        label = "Dropdown menu",
        placeholder = "Select option",
        supportingText = "Hints",
        isError = isError,
    )

    val dropdownState = rememberTextFieldState()
    var isDropdownOpen by rememberSaveable { mutableStateOf(false) }

    EFDropdownMenuExternal(
        state = dropdownState,
        isDropdownOpen = isDropdownOpen,
        onClickDropdownButton = { isDropdownOpen = !isDropdownOpen },
        label = "DropdownMenu with external implementation",
        placeholder = "Select option",
        supportingText = "Hints",
        isError = isError,
    )
    if (isDropdownOpen) {
        Column(
            modifier = Modifier
                .border(1.dp, accentGrayPrimary, RoundedCornerShape(8.dp))
                .padding(16.dp)
        ) {
            Text("This is an example of custom list implementation")
            repeat(list.size) { i ->
                EFDropdownListItem(
                    text = list[i].text,
                    isSelected = list[i].isSelected,
                    onItemSelect = {
                        list.forEachIndexed { index, _ ->
                            list[index] = list[index].copy(isSelected = false)
                        }
                        list[i] = list[i].copy(isSelected = true)
                        isDropdownOpen = false
                        dropdownState.edit {
                            delete(0, length)
                            append(list[i].text)
                        }
                    },
                    hasCheckBox = true,
                    leadingIconResource = list[i].leadingIconResource
                )
            }
        }
    }
}
