package com.andersenlab.easyfin.uikit.inputs.menus.shared

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.delete
import androidx.compose.material3.DropdownMenu
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EFDropdownList(
    itemsList: List<EFDropdownListItemClass>,
    isOpened: Boolean,
    onDropdownClose: () -> Unit,
    onItemSelect: (index: Int) -> Unit,
    state: TextFieldState?,
    isMultiselect: Boolean = false,
) {
    DropdownMenu(
        expanded = isOpened,
        onDismissRequest = onDropdownClose,
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.background(neutralWhite)
    ) {
        itemsList.forEachIndexed { index, item ->
            Column {
                EFDropdownListItem(
                    text = item.text,
                    isSelected = item.isSelected,
                    onItemSelect = {
                        if (!isMultiselect) {
                            state?.edit {
                                delete(0, length)
                                append(item.text)
                            }
                            onDropdownClose()
                        }

                        onItemSelect(index)
                                   },
                    hasCheckBox = item.hasCheckBox,
                )

                if (index != itemsList.lastIndex) {
                    Box(
                        modifier = Modifier
                            .height(1.dp)
                            .padding(horizontal = 8.dp)
                            .fillMaxWidth()
                            .background(accentGrayExtraLight)
                    )
                }
            }
        }
    }
}
