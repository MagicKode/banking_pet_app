package com.andersenlab.easyfin.uikit.other_elements

// Temporary is not used in App

/*@Composable
fun EFInformationalPager(
    pagerState: PagerState = rememberPagerState { 3 },
    banners: List<InformationalBanner>
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(12.dp))
    ) {
        ImagePager(
            pagerState = pagerState,
            banners = banners
        )
        BannerText(
            pagerState = pagerState,
            banners = banners
        )
    }
}

@Composable
fun ImagePager(
    pagerState: PagerState,
    banners: List<InformationalBanner>
) {
    HorizontalPager(
        state = pagerState,
        key = { it },
        modifier = Modifier.fillMaxWidth()
    ) { pageIndex ->
        Image(
            painter = painterResource(id = banners[pageIndex].imageRes),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun BannerText(
    pagerState: PagerState,
    banners: List<InformationalBanner>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black.copy(alpha = 0.5f))
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = banners.getOrElse(pagerState.currentPage) {
                    InformationalBanner(
                        0,
                        R.string.attention.toString(),
                        R.string.pay_attention.toString()
                    )
                }.title,
                style = s2SubtitleTextStyle,
                color = Color.White
            )
            Text(
                text = banners.getOrElse(pagerState.currentPage) {
                    InformationalBanner(
                        0,
                        R.string.attention.toString(),
                        R.string.pay_attention.toString()
                    )
                }.description,
                style = captionTextStyle,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        EFPageIndicator(
            pageCount = pagerState.pageCount,
            currentPage = pagerState.currentPage,
            activeColor = Color.White,
            inactiveColor = Color.Gray,
            circleSize = 8.dp,
            circlePadding = 4.dp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EFInformationalPagerPreview() {
    MaterialTheme {
        EFInformationalPager(
            pagerState = rememberPagerState { 3 },
            banners = listOf(
                InformationalBanner(
                    imageRes = R.drawable.advertising_banner,
                    title = stringResource(R.string.attention_text),
                    description = stringResource(R.string.attention_description)
                ),
                InformationalBanner(
                    imageRes = R.drawable.advertising_banner,
                    title = stringResource(R.string.attention_text),
                    description = stringResource(R.string.attention_description)
                ),
                InformationalBanner(
                    imageRes = R.drawable.advertising_banner,
                    title = stringResource(R.string.attention_text),
                    description = stringResource(R.string.attention_description)
                )
            )
        )
    }
}

data class InformationalBanner(
    val imageRes: Int,
    val title: String,
    val description: String
)*/
