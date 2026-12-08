package com.andersenlab.easyfin.welcomescreen.presentation

import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.andersenlab.easyfin.core.R
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.buttons.EFTextButton
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.h2HeadlineBoldTextStyle
import kotlinx.coroutines.delay

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit,
) {

    val pages = listOf(
        WelcomePage(
            image = R.drawable.about_our_team,
            title = stringResource(R.string.digital_bank),
            description = stringResource(R.string.digital_bank_subtitle)
        ),
        WelcomePage(
            image = R.drawable.digital_nomad_working_near_beach,
            title = stringResource(R.string._24_7_accessibility),
            description = stringResource(R.string.accessibility_subtitle)
        ),
        WelcomePage(
            image = R.drawable.pie_and_charts,
            title = stringResource(R.string.personalized_tools),
            description = stringResource(R.string.personalized_tools_subtitle)
        )
    )

    val pagerState = rememberPagerState(pageCount = { pages.size })

    Column(
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            WelcomePager(
                pages = pages,
                pagerState = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
            )

            AutoScrollingPager(
                pagerState = pagerState
            )

            PagerIndicator(
                pageCount = pages.size,
                currentPage = pagerState.currentPage,
                modifier = Modifier
                    .height(50.dp)
                    .fillMaxWidth()
            )
        }

        WelcomeButtons(
            onLoginClick = onLoginClick,
            onSignUpClick = onSignUpClick,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun WelcomePager(
    pages: List<WelcomePage>,
    pagerState: PagerState,
    modifier: Modifier = Modifier
) {
    HorizontalPager(
        state = pagerState,
        modifier = modifier,
    ) { position ->
        WelcomePageComponent(pages[position])
    }
}

@Composable
private fun WelcomePageComponent(page: WelcomePage) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Image(
            painter = painterResource(id = page.image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        )

        Text(
            text = page.title,
            style = h2HeadlineBoldTextStyle,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = page.description,
            textAlign = TextAlign.Center,
            style = body1TextStyle,
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
        )
    }
}

@Composable
fun PagerIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { iteration ->
            val color = if (currentPage == iteration) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.secondary
            }
            Box(
                modifier = Modifier
                    .padding(2.dp)
                    .size(8.dp)
                    .background(
                        color = color,
                        shape = CircleShape
                    )
            )
        }
    }
}

@Composable
fun WelcomeButtons(
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .padding(bottom = 28.dp)
    ) {

        EFPrimaryButton(
            buttonText = stringResource(R.string.welcome_screen_sign_in_action),
            isEnabled = true,
            onClick = onLoginClick
        )

        EFTextButton(
            buttonText = stringResource(R.string.welcome_screen_sign_up_action),
            isEnabled = true,
            onClick = onSignUpClick
        )
    }
}

@Composable
fun AutoScrollingPager(
    pagerState: PagerState,
    intervalMillis: Long = 4000L,
    animationDurationMillis: Int = 400
) {
    var shouldAutoScroll by remember { mutableStateOf(true) }

    LaunchedEffect(pagerState.isScrollInProgress) {
        if (!pagerState.isScrollInProgress) {
            shouldAutoScroll = !shouldAutoScroll
        }
    }

    LaunchedEffect(shouldAutoScroll) {
        while (true) {
            delay(intervalMillis)
            val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
            pagerState.animateScrollToPage(
                page = nextPage,
                animationSpec = tween(animationDurationMillis)
            )
        }
    }
}

data class WelcomePage(
    val image: Int,
    val title: String,
    val description: String
)

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun WelcomeScreenPreview() {
    MaterialTheme {
        WelcomeScreen(
            onLoginClick = {},
            onSignUpClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomePagePreview() {
    MaterialTheme {
        WelcomePageComponent(
            page = WelcomePage(
                image = R.drawable.digital_nomad_working_near_beach,
                title = "Digital bank",
                description = "Experience financial freedom with our fully digital bank, featuring instant transfers, and top-tier security."
            )
        )
    }
}
