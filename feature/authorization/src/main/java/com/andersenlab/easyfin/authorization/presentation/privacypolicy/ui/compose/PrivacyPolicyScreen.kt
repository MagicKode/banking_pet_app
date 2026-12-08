package com.andersenlab.easyfin.authorization.presentation.privacypolicy.ui.compose

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.authorization.R
import com.andersenlab.easyfin.authorization.presentation.compose.SignUpContinueButton
import com.andersenlab.easyfin.authorization.presentation.compose.camera.reusables.buttons.BackButton
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.PrivacyPolicyViewModel
import com.andersenlab.easyfin.authorization.presentation.privacypolicy.state.PrivacyPolicyEvent
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralBlack
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.h3HeadlineMediumTextStyle
import com.andersenlab.easyfin.uikit.theme.h4HeadlineMediumTextStyle

@Composable
internal fun PrivacyPolicyScreen(
    onClickBack: () -> Unit,
    onAccept: () -> Unit
) {
    val viewModel: PrivacyPolicyViewModel = hiltViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()

    val scrollState = rememberScrollState()
    var privacyPolicyStart by remember { mutableStateOf<Float?>(null) }
    var termsOfUseStart by remember { mutableStateOf<Float?>(null) }
    val currentScrollPosition = remember { mutableStateOf(0f) }
    var toolbarHeight by remember { mutableStateOf(0f) }

    val scrollToPrivacyPolicy = remember { mutableStateOf(false) }
    val scrollToTermsOfUse = remember { mutableStateOf(false) }

    val density = LocalDensity.current.density
    val fontScale = LocalDensity.current.fontScale
    val screenHeight = LocalDensity.current.run { LocalConfiguration.current.screenHeightDp.dp.toPx() }
    var textWidth by remember { mutableFloatStateOf(0f) }

    val verticalOffset = 36
    val positionThreshold = verticalOffset * fontScale

    val move by calculateMove(scrollState, positionThreshold, density)
    val h3fontSize = h3HeadlineMediumTextStyle.fontSize.value.toInt()
    val h4fontSize = h4HeadlineMediumTextStyle.fontSize.value.toInt()
    // Change factor from one font size to another
    val (factor0to1, fontFactor) = calculateFontFactor(move, positionThreshold, density, h3fontSize, h4fontSize)

    val scaledXOffset = ((1 - (1 / fontFactor)) * textWidth) / 2 / density
    val verticalXOffset = verticalOffset * factor0to1
    val totalXOffset = scaledXOffset + verticalXOffset
    val verticalYOffset = positionThreshold - (move / density)

    LaunchedEffect(Unit) {
        viewModel.handleEvent(PrivacyPolicyEvent.OnScreenHeightDefined(screenHeight))
    }

    LaunchedEffect(scrollState.value) {
        viewModel.handleEvent(PrivacyPolicyEvent.OnScroll(scrollState.value))
    }

    Box(
        modifier = Modifier
            .background(neutralWhite)
            .padding(16.dp)
    ) {
        Column {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(neutralWhite)
                    .verticalScroll(
                        scrollState,
                    )
                    .onGloballyPositioned { coordinates ->
                        viewModel.handleEvent(
                            PrivacyPolicyEvent.OnContentHeightChanged(coordinates.size.height.toFloat())
                        )
                    }
            ) {
                // Composables with small alpha compensate the space for animated title
                Text(
                    text = stringResource(R.string.policy_and_terms_of_use),
                    style = h4HeadlineMediumTextStyle,
                    color = neutralBlack.copy(alpha = 0.00001f),
                )

                Text(
                    text = " \n" + stringResource(R.string.policy_and_terms_of_use),
                    style = h3HeadlineMediumTextStyle,
                    color = neutralBlack.copy(alpha = 0.00001f),
                    modifier = Modifier.onGloballyPositioned { coordinates ->
                        toolbarHeight = coordinates.size.height.toFloat()
                    },
                )

                PrivacyPolicyContent(
                    privacyPolicyStart = { if (privacyPolicyStart == null) privacyPolicyStart = it },
                    termsOfUseStart = { if (termsOfUseStart == null) termsOfUseStart = it }
                )
            }

            ConsentInfo(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                onPrivacyPolicyClick = { scrollToPrivacyPolicy.value = true },
                onTermsOfUseClick = { scrollToTermsOfUse.value = true }
            )

            SignUpContinueButton(
                onClick = { onAccept() },
                isEnabled = state.isButtonEnabled
            )
        }

        HandleScrollEffect(scrollToPrivacyPolicy, privacyPolicyStart, toolbarHeight, scrollState, currentScrollPosition)
        HandleScrollEffect(scrollToTermsOfUse, termsOfUseStart, toolbarHeight, scrollState, currentScrollPosition)

        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .background(neutralWhite)
                .padding(bottom = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.policy_and_terms_of_use),
                    style = h4HeadlineMediumTextStyle,
                    color = neutralBlack,
                    modifier = Modifier
                        .weight(1f)
                        .onGloballyPositioned { coordinates ->
                            textWidth = coordinates.size.width.toFloat()
                        }
                        .scale(fontFactor)
                        .offset(
                            // compensating scaling + offset itself
                            x = totalXOffset.dp,
                            y = verticalYOffset.dp
                        )
                )

                BackButton(
                    isWhite = false,
                    onClick = onClickBack,
                    modifier = Modifier
                        .offset(x = 24.dp)
                        .alpha(0.00001f)
                        .clickable(
                            enabled = false,
                            onClick = { } // is empty because this button is for sizing only
                        )
                )
            }

            BackButton(
                isWhite = false,
                onClick = onClickBack
            )
        }
    }
}

@Composable
private fun calculateMove(
    scrollState: ScrollState,
    positionThreshold: Float,
    density: Float
) = animateFloatAsState(
    targetValue = (scrollState.value.toFloat()).coerceAtMost(positionThreshold * density),
    animationSpec = tween(durationMillis = 10, easing = LinearEasing),
    label = "",
)

@Composable
private fun calculateFontFactor(
    move: Float,
    positionThreshold: Float,
    density: Float,
    h3fontSize: Int,
    h4fontSize: Int
): Pair<Float, Float> {
    val factor0to1 = move / (positionThreshold * density)
    val fontFactor = (h3fontSize - (factor0to1 * (h3fontSize - h4fontSize))) / h4fontSize
    return Pair(factor0to1, fontFactor)
}

@Composable
private fun HandleScrollEffect(
    shouldScroll: MutableState<Boolean>,
    targetPosition: Float?,
    toolbarHeight: Float,
    scrollState: ScrollState,
    currentScrollPosition: MutableState<Float>
) {
    LaunchedEffect(shouldScroll.value) {
        if (shouldScroll.value && targetPosition != null) {
            scrollState.animateScrollTo((targetPosition - toolbarHeight - 20).toInt())
            currentScrollPosition.value = targetPosition
        }
        shouldScroll.value = false
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun PrivacyPolicyScreenPreview() {
    PrivacyPolicyScreen(
        onClickBack = { },
        onAccept = { }
    )
}
