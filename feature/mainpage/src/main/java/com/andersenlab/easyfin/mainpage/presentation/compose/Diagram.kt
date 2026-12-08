package com.andersenlab.easyfin.mainpage.presentation.compose

// Temporary is not used in App

/*@Composable
fun Diagram(
    incomeList: List<EFGraphEntry>,
    expenseList: List<EFGraphEntry>,
    yMarks: Int = 4,
    graphHeight: Dp = 100.dp,
    verticalPadding: Dp = 8.dp,
    stepDistance: Float = 125f,
    smoothFactor: Float = 0.16f,
) {
    var isViewMore by remember { mutableStateOf(false) }
    val graphs = if (!isViewMore) {
        listOf(
            EFGraph(incomeList, "Income", accentYellowDark),
            EFGraph(expenseList, "Expense", accentYellowSecondary)
        )
    } else {
        var balanceList = calculateBalance(incomeList, expenseList)

        // TODO delete when start using real data (and when requirements will be known)
        balanceList = balanceList.map { it.copy(amount = it.amount + 3000) }

        listOf(
            EFGraph(balanceList, "Balance", accentYellowSecondary),
        )
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
            .background(
                color = neutralWhite,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 12.dp)
            .padding(bottom = 12.dp)
    ) {
        DashboardHeader(
            incomeList = incomeList,
            expenseList = expenseList,
            onClickIsViewMore = { isViewMore = !isViewMore }
        )

        EFDiagramGraph(
            graphs = graphs,
            yMarks = yMarks,
            graphHeight = graphHeight,
            verticalPadding = verticalPadding,
            stepDistance = stepDistance,
            smoothFactor = smoothFactor,
            showCircles = !isViewMore,
            showGradient = isViewMore,
        )
    }
}

@Composable
private fun DashboardHeader(
    incomeList: List<EFGraphEntry>,
    expenseList: List<EFGraphEntry>,
    onClickIsViewMore: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.analytics),
            style = s1SubtitleTextStyle,
            color = neutralBlack,
        )

        if (incomeList.isNotEmpty() && expenseList.isNotEmpty()) {
            TextButton(
                onClick = onClickIsViewMore
            ) {
                Text(
                    text = stringResource(R.string.analytics_view_more),
                    style = tagMediumTextStyle,
                    color = systemLink,
                )
            }
        }
    }
}

private fun calculateBalance(
    incomeList: List<EFGraphEntry>,
    expenseList: List<EFGraphEntry>
): List<EFGraphEntry> {
    val balanceList = mutableListOf<EFGraphEntry>()
    var incomeIndex = 0
    var expenseIndex = 0

    while (incomeIndex < incomeList.size || expenseIndex < expenseList.size) {
        val income = incomeList.getOrNull(incomeIndex)
        val expense = expenseList.getOrNull(expenseIndex)

        when {
            income != null && expense != null && income.date.roundToDay == expense.date.roundToDay -> {
                balanceList.add(EFGraphEntry(income.amount - expense.amount, income.date))
                incomeIndex++
                expenseIndex++
            }

            income != null && (expense == null || income.date.roundToDay > expense.date.roundToDay) -> {
                balanceList.add(EFGraphEntry(income.amount, income.date))
                incomeIndex++
            }

            expense != null -> {
                balanceList.add(EFGraphEntry(-expense.amount, expense.date))
                expenseIndex++
            }
        }
    }
    return balanceList
}

@Preview
@Composable
fun DashboardPreview() {
    val incomeList = mutableListOf<EFGraphEntry>()
    val expenseList = mutableListOf<EFGraphEntry>()
    repeat(12) {
        incomeList.add(
            EFGraphEntry(
                amount = Random.nextInt(0, 3000),
                date = System.currentTimeMillis() - (MILLISECONDS_IN_DAY * it)
            )
        )
        expenseList.add(
            EFGraphEntry(
                amount = Random.nextInt(0, 3000),
                date = System.currentTimeMillis() - (MILLISECONDS_IN_DAY * it)
            )
        )
    }

    Diagram(incomeList, expenseList)
}*/
