package com.andersenlab.easyfin.account.impl.presentation.accountFilter

import ObserveEffects
import android.annotation.SuppressLint
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonColors
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByDate
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByType
import com.andersenlab.easyfin.account.impl.domain.model.AccountSortByAmount
import com.andersenlab.easyfin.account.impl.domain.model.ActiveInputForDate
import com.andersenlab.easyfin.uikit.buttons.EFHeaderWithBackButton
import com.andersenlab.easyfin.uikit.buttons.EFPrimaryButton
import com.andersenlab.easyfin.uikit.inputs.sharedelements.EFBaseTextInput
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGraySecondary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentGrayTetriary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.accentYellowPrimary
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.mainPageBackground
import com.andersenlab.easyfin.uikit.theme.EasyFinColors.neutralWhite
import com.andersenlab.easyfin.uikit.theme.body1TextStyle
import com.andersenlab.easyfin.uikit.theme.s1SubtitleTextStyle
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.Calendar
import com.andersenlab.easyfin.uikit.R as UikitR

@Composable
internal fun AccountFilterScreen(
    navigateBack: () -> Unit,
    navigateToSearchScreen: () -> Unit
) {
    val viewModel: AccountFilterViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ObserveEffects(viewModel.effectsFlow) { effect ->
        when (effect) {
            AccountFilterEffect.NavigateBack -> navigateBack()
            is AccountFilterEffect.NavigateToSearchScreen -> {
                navigateToSearchScreen()
            }
        }
    }

    AccountFilterContent(uiState = uiState, eventEmitter = viewModel::handleEvent)
}

@SuppressLint("NewApi")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AccountFilterContent(
    uiState: (AccountFilterState),
    eventEmitter: (AccountFilterEvent) -> Unit,
) {
    val datePickerState = rememberDatePickerState()
    val customDatePickerScheme = lightColorScheme(
        primary = accentYellowPrimary,
        onPrimary = Color.White,
        primaryContainer = accentGrayTetriary,
        onPrimaryContainer = Color.Black,
        surface = accentGrayTetriary,
        onSurface = Color.Black,
    )

    val selectedDateMillis = datePickerState.selectedDateMillis

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainPageBackground)
            .padding(horizontal = 16.dp)
    ) {

        EFHeaderWithBackButton(
            onClick = { eventEmitter.invoke(AccountFilterEvent.OnNavigateBackButton) },
            title = (stringResource(R.string.account_filter_header)),
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 16.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(neutralWhite)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = stringResource(R.string.account_filter_by_type),
                style = s1SubtitleTextStyle,
                modifier = Modifier.padding(16.dp)
            )
            Column(
                modifier = Modifier
                    .selectableGroup()
                    .padding(start = 8.dp)
            ) {
                AccountFilterByType.entries.forEach { text ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .selectable(
                                selected = (text == uiState.filterByType),
                                onClick = { eventEmitter.invoke(AccountFilterEvent.OnChangeType(text)) },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            colors = RadioButtonColors(
                                unselectedColor = accentYellowPrimary,
                                selectedColor = accentYellowPrimary,
                                disabledSelectedColor = accentYellowPrimary,
                                disabledUnselectedColor = accentYellowPrimary
                            ),
                            selected = (text == uiState.filterByType),
                            onClick = null
                        )
                        Text(
                            text = text.name,
                            style = body1TextStyle,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            Text(
                text = stringResource(R.string.account_filter_by_date),
                style = s1SubtitleTextStyle,
                modifier = Modifier.padding(16.dp)
            )
            Column(
                modifier = Modifier
                    .selectableGroup()
                    .padding(start = 8.dp)
            ) {
                AccountFilterByDate.entries.forEach { text ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .selectable(
                                selected = (text == uiState.filterByDate),
                                onClick = { eventEmitter.invoke(AccountFilterEvent.OnChangeDate(text)) },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            colors = RadioButtonColors(
                                unselectedColor = accentYellowPrimary,
                                selectedColor = accentYellowPrimary,
                                disabledSelectedColor = accentYellowPrimary,
                                disabledUnselectedColor = accentYellowPrimary
                            ),
                            selected = (text == uiState.filterByDate),
                            onClick = null
                        )
                        Text(
                            text = text.name,
                            style = body1TextStyle,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            if (uiState.isDataPickerActive) {
                MaterialTheme(colorScheme = customDatePickerScheme) {
                    DatePickerDialog(
                        onDismissRequest = { eventEmitter.invoke(AccountFilterEvent.OnDataPickerIsActive) },
                        confirmButton = {
                            TextButton(onClick = {
                                selectedDateMillis?.let {
                                    val date = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                        Instant.ofEpochMilli(it)
                                            .atZone(ZoneId.systemDefault())
                                            .toLocalDate()
                                    } else {
                                        Calendar.getInstance().apply {
                                            timeInMillis = it
                                        }.let { calendar ->
                                            LocalDate.of(
                                                calendar.get(Calendar.YEAR),
                                                calendar.get(Calendar.MONTH) + 1,
                                                calendar.get(Calendar.DAY_OF_MONTH)
                                            )
                                        }
                                    }
                                    when (uiState.activeInputForDate) {
                                        null -> {
                                            // Optionally handle case when no field is active
                                        }

                                        ActiveInputForDate.FROM -> eventEmitter.invoke(
                                            AccountFilterEvent.OnChooseDateFrom(
                                                newDateFrom = date
                                            )
                                        )

                                        ActiveInputForDate.TO -> eventEmitter.invoke(
                                            AccountFilterEvent.OnChooseDateTo(
                                                newDateTo = date
                                            )
                                        )
                                    }
                                }
                                eventEmitter.invoke(AccountFilterEvent.OnDataPickerIsActive)
                            }) {
                                Text(stringResource(UikitR.string.ok))
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = {
                                eventEmitter.invoke(AccountFilterEvent.OnDataPickerIsActive)
                            }) { Text(stringResource(UikitR.string.cancel)) }
                        }
                    ) { DatePicker(state = datePickerState) }
                }
            }

            if (uiState.isDatePickerFieldsActive) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(32.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                eventEmitter.invoke(AccountFilterEvent.OnClickCalendarDateFrom)
                            }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                        ) {
                            EFBaseTextInput(
                                modifier = Modifier
                                    .height(49.dp),
                                label = stringResource(R.string.filter_by_amount_from),
                                state = uiState.filterByStartDate,
                                isReadOnly = true,
                                trailingIconContent = {
                                    IconButton(
                                        onClick = { eventEmitter.invoke(AccountFilterEvent.OnClickCalendarDateFrom) },
                                        modifier = Modifier
                                            .requiredSize(48.dp)
                                            .offset(8.dp, 0.dp)
                                    ) {
                                        Icon(
                                            painter = painterResource(UikitR.drawable.calendar),
                                            contentDescription = stringResource(UikitR.string.select_date),
                                            tint = accentGraySecondary
                                        )
                                    }
                                },
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                eventEmitter.invoke(AccountFilterEvent.OnClickCalendarDateTo)
                            }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                        ) {
                            EFBaseTextInput(
                                modifier = Modifier.height(49.dp),
                                label = stringResource(R.string.filter_by_amount_to),
                                state = uiState.filterByEndDate,
                                isReadOnly = true,
                                trailingIconContent = {
                                    IconButton(
                                        onClick = { eventEmitter.invoke(AccountFilterEvent.OnClickCalendarDateTo) },
                                        modifier = Modifier
                                            .requiredSize(48.dp)
                                            .offset(8.dp, 0.dp)
                                    ) {
                                        Icon(
                                            painter = painterResource(UikitR.drawable.calendar),
                                            contentDescription = stringResource(UikitR.string.select_date),
                                            tint = accentGraySecondary
                                        )
                                    }
                                },
                            )
                        }
                    }
                }
            }

            Text(
                text = stringResource(R.string.account_filter_by_amount),
                style = s1SubtitleTextStyle,
                modifier = Modifier.padding(16.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    EFBaseTextInput(
                        modifier = Modifier.height(49.dp),
                        label = stringResource(R.string.filter_by_amount_from),
                        state = uiState.filterByMinAmount,
                        placeholder = (stringResource(R.string.place_holder)),
                        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Decimal),
                        onKeyboardAction = {
                            eventEmitter.invoke(
                                AccountFilterEvent.OnChangeMinAmount(uiState.filterByMinAmount.toString())
                            )
                        },
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    EFBaseTextInput(
                        modifier = Modifier.height(49.dp),
                        label = stringResource(R.string.filter_by_amount_to),
                        state = uiState.filterByMaxAmount,
                        placeholder = (stringResource(R.string.place_holder)),
                        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Decimal),
                        onKeyboardAction = {
                            eventEmitter.invoke(
                                AccountFilterEvent.OnChangeMinAmount(uiState.filterByMaxAmount.toString())
                            )
                        },
                    )
                }
            }

            Text(
                text = stringResource(R.string.sort_by_amount),
                style = s1SubtitleTextStyle,
                modifier = Modifier.padding(16.dp)
            )
            Column(
                modifier = Modifier
                    .selectableGroup()
                    .padding(start = 8.dp, bottom = 8.dp)
            ) {
                AccountSortByAmount.entries.forEach { sortOption ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(49.dp)
                            .selectable(
                                selected = (sortOption == uiState.sortDirection),
                                onClick = { eventEmitter.invoke(AccountFilterEvent.OnChangeSortAmount(sortOption)) },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            colors = RadioButtonColors(
                                unselectedColor = accentYellowPrimary,
                                selectedColor = accentYellowPrimary,
                                disabledSelectedColor = accentYellowPrimary,
                                disabledUnselectedColor = accentYellowPrimary
                            ),
                            selected = (sortOption == uiState.sortDirection),
                            onClick = null
                        )
                        Text(
                            text = when (sortOption) {
                                AccountSortByAmount.ASCENDING -> stringResource(R.string.sorting_ascending)
                                AccountSortByAmount.DESCENDING -> stringResource(R.string.sorting_descending)
                            },
                            style = body1TextStyle,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(mainPageBackground)
                .padding(bottom = 16.dp)
        ) {
            EFPrimaryButton(
                buttonText = stringResource(R.string.account_filter_apply),
                isEnabled = true,
                onClick = {
                    eventEmitter.invoke(AccountFilterEvent.OnApplyButton)
                },
            )
        }
    }
}
