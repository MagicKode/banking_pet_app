package com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayExtraLight
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.LinkType
import com.andersenlab.easyfin.uikit.theme.EasyFinTheme
import com.andersenlab.easyfin.uikit.theme.body2TextStyle

@Composable
fun ConsentInfo(
    modifier: Modifier,
    onPrivacyPolicyClick: () -> Unit,
    onTermsOfUseClick: () -> Unit
) {
    val linkData = LinkData(
        fullText = stringResource(R.string.policy_by_clicking_on_accept_button),
        linksList = listOf(
            Link(
                linkText = stringResource(R.string.policy_privacy_policy),
                linkInfo = LinkType.PRIVACY_POLICY.name,
                style = SpanStyle(color = systemLink),
            ),
            Link(
                linkText = stringResource(R.string.policy_the_terms_of_use),
                linkInfo = LinkType.TERMS_OF_USE.name,
                style = SpanStyle(color = systemLink),
            )
        )
    )

    var textLayoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }

    val annotatedString = buildAnnotatedString {
        append(linkData.fullText)

        linkData.linksList.forEach { link ->
            var startIndex = linkData.fullText.indexOf(link.linkText)
            while (startIndex >= 0) {
                val endIndex = startIndex + link.linkText.length
                addStyle(
                    style = link.style,
                    start = startIndex,
                    end = endIndex
                )

                addStringAnnotation(
                    tag = link.linkInfo ?: "",
                    annotation = link.linkInfo ?: "",
                    start = startIndex,
                    end = endIndex
                )

                startIndex = linkData.fullText.indexOf(link.linkText, endIndex)
            }
        }
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(accentGrayExtraLight)
            .padding(16.dp)
    ) {
        Text(
            text = annotatedString,
            style = body2TextStyle,
            color = accentGrayPrimary,
            onTextLayout = { textLayoutResult = it },
            modifier = modifier.pointerInput(Unit) {
                detectTapGestures { offset ->
                    textLayoutResult?.let { layoutResult ->
                        val position = layoutResult.getOffsetForPosition(offset)
                        val annotations = annotatedString.getStringAnnotations(position, position)
                        annotations.firstOrNull()?.let { annotation ->
                            when (annotation.tag) {
                                LinkType.PRIVACY_POLICY.name -> {
                                    onPrivacyPolicyClick()
                                }

                              LinkType.TERMS_OF_USE.name -> {
                                    onTermsOfUseClick()
                               }
                            }
                        }
                    }
                }
            }
        )
    }
}

private data class LinkData(
    val fullText: String,
    val linksList: List<Link>
)

private data class Link(
    val linkText: String,
    val linkInfo: String? = null,
    val style: SpanStyle,
)

@Preview(showBackground = true)
@Composable
internal fun ConsentInfoPreview() {
    EasyFinTheme {
        ConsentInfo(
            Modifier,
            onPrivacyPolicyClick = {},
            onTermsOfUseClick = {}
        )
    }
}
