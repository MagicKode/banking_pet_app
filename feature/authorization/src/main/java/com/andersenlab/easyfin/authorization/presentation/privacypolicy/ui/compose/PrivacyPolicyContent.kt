package com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose

import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.systemLink
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.uikit.theme.body2TextStyle
import com.andersenlab.easyfin.uikit.theme.h4HeadlineMediumTextStyle
import com.andersenlab.easyfin.uikit.theme.helpTextStyle

@Composable
internal fun PrivacyPolicyContent(
    privacyPolicyStart: (Float) -> Unit,
    termsOfUseStart: (Float) -> Unit
) {

    val context = LocalContext.current

    var privacyPolicyPositionSaved by remember { mutableStateOf(false) }
    var termsOfUsePositionSaved by remember { mutableStateOf(false) }

    val datePublished = remember {
        buildAnnotatedString {
            append(context.getString(R.string.policy_published_on))
            withStyle(
                SpanStyle(fontWeight = FontWeight.Medium)
            ) {
                append(context.getString(R.string.policy_published_date))
            }
        }
    }

    val titleStyle = remember {
        SpanStyle(
            fontSize = h4HeadlineMediumTextStyle.fontSize,
            fontWeight = h4HeadlineMediumTextStyle.fontWeight,
            fontStyle = h4HeadlineMediumTextStyle.fontStyle
        )
    }

    val privacyPolicy = remember {
        buildAnnotatedString {
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_privacy_policy_title))
            }
            append(context.getString(R.string.policy_andersen_bank_hereinafter_the_bank_))
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_definitions))
            }
            append(context.getString(R.string.policy_personal_information_means_any_information))
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_applicability))
            }
            append(context.getString(R.string.policy_this_privacy_policy_is_applicable))
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_purpose_of_collection_and_use))
            }
            append(context.getString(R.string.policy_the_bank_collects_and_uses))
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_disclosure_of_personal_information))
            }
            append(context.getString(R.string.policy_the_personal_information_collected_by_the_bank))
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_reasonable_security_practices))
            }
            append(context.getString(R.string.policy_the_security_of_personal_information))
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_contact_information))
            }
            append(context.getString(R.string.policy_in_order_to_address))
            withLink(
                LinkAnnotation.Url(
                    url = "",
                    styles = TextLinkStyles(
                        style = SpanStyle(
                            color = systemLink,
                            textDecoration = TextDecoration.Underline
                        )
                    )
                )
            ) {
                append(context.getString(R.string.policy_andersenbank_pl))
            }
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_notice_of_change))
            }
            append(context.getString(R.string.policy_the_bank_may_from_time_to_time))
        }
    }

    val termsOfUse = remember {
        buildAnnotatedString {
            withStyle(titleStyle) {
                append(context.getString(R.string.policy_terms_of_use_title))
            }
            append(context.getString(R.string.policy_by_downloading_and_using))
        }
    }

    Column {
        Text(
            text = datePublished,
            style = helpTextStyle,
            color = accentGrayPrimary
        )

        Text(
            text = privacyPolicy,
            style = body2TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .onGloballyPositioned { coordinates ->
                    if (privacyPolicyPositionSaved.not()) {
                        privacyPolicyStart(coordinates.positionInRoot().y)
                        privacyPolicyPositionSaved = true
                    }
                }
        )

        Text(
            text = termsOfUse,
            style = body2TextStyle,
            color = neutralBlack,
            modifier = Modifier
                .onGloballyPositioned { coordinates ->
                    if (termsOfUsePositionSaved.not()) {
                        termsOfUseStart(coordinates.positionInRoot().y)
                        termsOfUsePositionSaved = true
                    }
                }
        )
    }
}
