package com.andersenlab.easyfin.mainpage.presentation.compose

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.andersenlab.easyfin.mainpage.R
import com.andersenlab.easyfin.mainpage.presentation.model.TemplateItem
import com.andersenlab.easyfin.uikit.theme.captionTextStyle
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle
import com.andersenlab.easyfin.uikit.theme.tagMediumTextStyle
import com.andersenlab.easyfin.uikit.R as uiKitR

@Composable
fun TemplatesComponent(
    clickableText: String,
    templates: List<TemplateItem>,
    onClickableTextClick: () -> Unit,
    onTemplateClick: (TemplateItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        TemplatesHeader(
            clickableText = clickableText,
            onClickableTextClick = onClickableTextClick
        )
        TemplatesList(
            templates = templates,
            onItemClick = onTemplateClick
        )
    }
}

@Composable
private fun TemplatesHeader(
    clickableText: String,
    onClickableTextClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.main_page_templates),
            style = s1SubtitleTextStyle,
            fontSize = 16.sp,
        )
        Text(
            text = clickableText,
            color = systemLink,
            style = tagMediumTextStyle,
            fontSize = 12.sp,
            modifier = Modifier.clickable { onClickableTextClick() }
        )
    }
}

@Composable
private fun TemplatesList(templates: List<TemplateItem>, onItemClick: (TemplateItem) -> Unit) {
    if (templates.isEmpty()) {
        Text(stringResource(R.string.main_page_no_templates_available))
    } else {
        LazyRow(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(templates, key = { it.id }) { template ->
                TemplateItemCard(template = template, onClick = { onItemClick(template) })
            }
        }
    }
}

@Composable
private fun TemplateItemCard(template: TemplateItem, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(width = 58.dp, height = 66.dp)
            .clickable { onClick() }
            .padding(horizontal = 5.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .background(color = accentGrayExtraLight, shape = CircleShape)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(template.iconResId)
                        .decoderFactory(SvgDecoder.Factory())
                        .crossfade(true)
                        .build(),
                    contentDescription = "Icon for ${template.label}",
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                modifier = Modifier.height(12.dp),
                text = template.label,
                color = neutralBlack,
                style = captionTextStyle,
                fontSize = 10.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TemplatesSectionPreview() {
    val mockTemplates = listOf(
        TemplateItem(id = 1, iconResId = uiKitR.drawable.card_transfer, label = "Grandma"),
        TemplateItem(id = 2, iconResId = uiKitR.drawable.type_phone, label = "Phone"),
        TemplateItem(id = 3, iconResId = uiKitR.drawable.school, label = "Education"),
        TemplateItem(id = 4, iconResId = uiKitR.drawable.percent, label = "For car"),
        TemplateItem(id = 5, iconResId = uiKitR.drawable.percent, label = "For car")
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .width(360.dp)
            .height(200.dp)
            .background(Color.LightGray)
            .padding(16.dp)
    ) {
        TemplatesComponent(
            templates = mockTemplates,
            onTemplateClick = { template -> println("Clicked on ${template.label}") },
            clickableText = "See all",
            onClickableTextClick = { println("Clicked on see all") }
        )
    }
}
