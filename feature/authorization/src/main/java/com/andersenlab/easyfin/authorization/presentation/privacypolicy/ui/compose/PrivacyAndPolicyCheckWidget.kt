package com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import com.andersenlab.easyfin.uikit.theme.body2TextStyle

private const val PRIVACY = "PRIVACY"
private const val TERMS = "TERMS"

@Composable
fun PrivacyAndPolicyCheckWidget(
    modifier: Modifier = Modifier,
    isPrivacyAccepted: Boolean,
    onPrivacyUpdated: () -> Unit,
    onPrivacyClicked: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        CustomAmberCheckbox(
            checked = isPrivacyAccepted,
            onCheckedChange = { onPrivacyUpdated() },
        )
        PrivacyPolicyAndTermsText(
            modifier = modifier.padding(4.dp),
            startOfText = R.string.i_have_read_and_agree_to_the_string_part,
            onPrivacyPolicyClick = onPrivacyClicked,
            onTermsOfUseClick = onPrivacyClicked,
        )
    }
}

@Composable
fun CustomAmberCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Box(
        modifier = Modifier
            .padding(12.dp)
            .size(18.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(if (checked) accentYellowPrimary else Color.Transparent)
            .border(
                width = if (checked) 0.dp else 2.dp,
                color = if (checked) Color.Transparent else accentYellowPrimary,
                shape = RoundedCornerShape(4.dp)
            )
            .clickable { onCheckedChange(!checked) },
        contentAlignment = Alignment.Center
    ) {
        if (checked) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "",
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
fun PrivacyPolicyAndTermsText(
    onPrivacyPolicyClick: () -> Unit,
    onTermsOfUseClick: () -> Unit,
    @StringRes startOfText: Int,
    modifier: Modifier = Modifier
) {
    val annotatedText = createPrivacyPolicyAnnotatedText(startOfText = startOfText)
    var textLayoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }

    Text(
        text = annotatedText,
        style = body2TextStyle,
        onTextLayout = { textLayoutResult = it },
        modifier = modifier.pointerInput(Unit) {
            detectTapGestures { offset ->
                textLayoutResult?.let { layoutResult ->
                    val position = layoutResult.getOffsetForPosition(offset)
                    val annotations = annotatedText.getStringAnnotations(position, position)
                    annotations.firstOrNull()?.let { annotation ->
                        when (annotation.tag) {
                            PRIVACY -> onPrivacyPolicyClick()
                            TERMS -> onTermsOfUseClick()
                        }
                    }
                }
            }
        }
    )
}

@Composable
private fun createPrivacyPolicyAnnotatedText(@StringRes startOfText: Int) = buildAnnotatedString {
    val privacyText = stringResource(R.string.privacy_policy_string_part)
    val termsText = stringResource(R.string.terms_of_use_string_part)

    append(stringResource(startOfText))

    val privacyStart = length
    append(privacyText)
    addStyle(SpanStyle(color = systemLink), start = privacyStart, end = privacyStart + privacyText.length)
    addStringAnnotation(
        tag = PRIVACY,
        annotation = stringResource(R.string.privacy_annotation),
        start = privacyStart,
        end = privacyStart + privacyText.length
    )

    append(stringResource(R.string.and_the_string_part))

    val termsStart = length
    append(termsText)
    addStyle(SpanStyle(color = systemLink), start = termsStart, end = termsStart + termsText.length)
    addStringAnnotation(
        tag = TERMS,
        annotation = stringResource(R.string.terms_annotation),
        start = termsStart,
        end = termsStart + termsText.length
    )

    append(".")
}

@Preview
@Composable
fun PreviewPrivacyPolicyAndTermsText() {
    PrivacyAndPolicyCheckWidget(
        isPrivacyAccepted = false,
        onPrivacyUpdated = { },
        onPrivacyClicked = { },
    )
}
