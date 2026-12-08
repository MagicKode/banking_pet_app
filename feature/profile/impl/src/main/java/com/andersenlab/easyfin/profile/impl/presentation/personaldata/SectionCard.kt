package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.profile.impl.domain.model.PersonalDataSection
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary

@Composable
internal fun SectionCard(section: PersonalDataSection, onEdit: () -> Unit) {
    DataCard(
        titleRes = section.personalDataSubgroup.titleRes,
        onEdit = onEdit
    ) {
        section.personalDataItems.forEach { item ->
            InfoItem(
                label = item.labelRes,
                value = item.value,
                iconRes = item.iconRes
            )
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                thickness = 1.dp,
                color = accentGrayTetriary
            )
        }
    }
}
