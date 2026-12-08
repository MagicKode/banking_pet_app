package com.andersenlab.easyfin.mainpage.presentation.compose

/*@Composable
internal fun CurrencyExchangeRateComponent(
    timestamp: Long,
    rates: List<CurrencyRate>,
    modifier: Modifier = Modifier
) {
    val formattedDate = formatDate(timestamp)

    Column(
        modifier = modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        CurrencyComponentHeader(
            dateText = formattedDate
        )
        Spacer(modifier = Modifier.height(24.dp))
        TableHeader()
        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.LightGray)
        Spacer(modifier = Modifier.height(10.dp))
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            rates.forEach {
                CurrencyRateRow(it)
            }
        }
    }
}

@Composable
private fun CurrencyComponentHeader(
    dateText: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.main_page_currency_exchange_rate),
            style = s1SubtitleTextStyle,
            fontSize = 16.sp,
        )
        Text(
            text = dateText,
            color = accentGrayPrimary,
            style = tagMediumTextStyle,
            fontSize = 12.sp
        )
    }
}

@Composable
private fun TableHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.main_page_currency),
            style = captionTextStyle,
            color = accentGrayPrimary,
            modifier = Modifier.weight(2f)
        )
        Text(
            text = stringResource(R.string.main_page_buy),
            style = captionTextStyle,
            color = accentGrayPrimary,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
        Text(
            text = stringResource(R.string.main_page_sell),
            style = captionTextStyle,
            color = accentGrayPrimary,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
    }
}

@SuppressLint("DefaultLocale")
@Composable
private fun CurrencyRateRow(rate: CurrencyRate) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(2f),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(rate.flagResId)
                    .decoderFactory(SvgDecoder.Factory())
                    .crossfade(true)
                    .build(),
                contentDescription = "Flag ${rate.currencyCode}",
                modifier = Modifier
                    .width(28.dp)
                    .height(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "1 ${rate.currencyCode}",
                style = helpTextStyle,
                color = neutralBlack
            )
        }
        Text(
            text = "${String.format("%.2f", rate.buyRate)} PLN",
            style = helpTextStyle,
            color = neutralBlack,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
        Text(
            text = "${String.format("%.2f", rate.sellRate)} PLN",
            style = helpTextStyle,
            color = neutralBlack,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CurrencyExchangeRateComponentPreview() {
    val mockRates = listOf(
        CurrencyRate(
            currencyCode = "USD",
            buyRate = BigDecimal("3.79"),
            sellRate = BigDecimal("3.96"),
            flagResId = "https://flagcdn.com/w320/al.png"
        ),
        CurrencyRate(
            currencyCode = "EUR",
            buyRate = BigDecimal("4.28"),
            sellRate = BigDecimal("4.34"),
            flagResId = "https://flagcdn.com/w320/al.png"
        )
    )

    val currentTimestamp = System.currentTimeMillis()

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(16.dp)
    ) {
        CurrencyExchangeRateComponent(
            timestamp = currentTimestamp,
            rates = mockRates
        )
    }
}*/
