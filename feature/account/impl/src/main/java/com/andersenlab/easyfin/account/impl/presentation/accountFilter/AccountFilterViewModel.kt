package com.andersenlab.easyfin.account.impl.presentation.accountFilter

import BaseViewModel
import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import androidx.compose.foundation.text.input.TextFieldState
import androidx.core.net.ParseException
import com.andersenlab.easyfin.account.impl.R
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilter
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByDate
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByType
import com.andersenlab.easyfin.account.impl.domain.model.AccountSortByAmount
import com.andersenlab.easyfin.account.impl.domain.model.ActiveInputForDate
import com.andersenlab.easyfin.account.impl.domain.repository.AccountFilterSessionRepository
import com.andersenlab.easyfin.transaction.api.domain.model.Transaction
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale.getDefault
import javax.inject.Inject

@HiltViewModel
internal class AccountFilterViewModel @Inject constructor(
    private val accountFilterSessionRepository: AccountFilterSessionRepository,
    @ApplicationContext private val context: Context
) :
    BaseViewModel<AccountFilterState, AccountFilterEvent, AccountFilterEffect>() {

    override fun produceInitialState(): AccountFilterState {
        return AccountFilterState()
    }

    @SuppressLint("NewApi")
    override fun handleEvent(event: AccountFilterEvent, state: AccountFilterState) {
        when (event) {
            AccountFilterEvent.OnNavigateBackButton -> sendEffect(AccountFilterEffect.NavigateBack)
            AccountFilterEvent.OnApplyButton -> {
                fakeFiltration(uiState.value.transactionsList)
                sendEffect(AccountFilterEffect.NavigateToSearchScreen)
            }

            is AccountFilterEvent.OnChangeType -> {
                setState { copy(filterByType = event.newType) }
            }

            is AccountFilterEvent.OnChangeDate -> {
                if (event.newDate == AccountFilterByDate.CUSTOM_PERIOD) {
                    setState { copy(filterByDate = event.newDate, isDatePickerFieldsActive = true) }
                } else {
                    setState { copy(filterByDate = event.newDate, isDatePickerFieldsActive = false) }
                }
            }

            is AccountFilterEvent.OnDataPickerIsActive -> {
                setState { copy(isDataPickerActive = uiState.value.isDataPickerActive.not()) }
            }

            is AccountFilterEvent.OnDateFieldIsActive -> {
                setState { copy(activeInputForDate = ActiveInputForDate.FROM) }
            }

            is AccountFilterEvent.OnChooseDateFrom -> {
                val formattedDate = event.newDateFrom.format(DATE_FORMATTER)
                setState { copy(filterByStartDate = TextFieldState(initialText = formattedDate)) }
            }

            is AccountFilterEvent.OnChooseDateTo -> {
                val formattedDate = event.newDateTo.format(DATE_FORMATTER)
                setState { copy(filterByEndDate = TextFieldState(initialText = formattedDate)) }
            }

            is AccountFilterEvent.OnClickCalendarDateFrom -> {
                setState {
                    copy(
                        activeInputForDate = ActiveInputForDate.FROM,
                        isDataPickerActive = isDataPickerActive.not()
                    )
                }
            }

            AccountFilterEvent.OnClickCalendarDateTo -> {
                setState {
                    copy(
                        activeInputForDate = ActiveInputForDate.TO,
                        isDataPickerActive = isDataPickerActive.not()
                    )
                }
            }

            is AccountFilterEvent.OnChangeMinAmount -> {
                setState { copy(filterByMinAmount = TextFieldState(event.minAmount)) }
            }

            is AccountFilterEvent.OnChangeMaxAmount -> {
                setState { copy(filterByMaxAmount = TextFieldState(event.maxAmount)) }
            }

            is AccountFilterEvent.OnIsActive -> {
                setState { copy(isFilterByAmountActive = event.isActive) }
            }

            AccountFilterEvent.OnApplyButton -> {
                fakeFiltration(uiState.value.transactionsList)
                sendEffect(AccountFilterEffect.NavigateToSearchScreen)
            }

            is AccountFilterEvent.OnChangeSortAmount -> {
                setState { copy(sortDirection = event.newSortAmount) }
            }
        }
    }

    internal fun fakeFiltration(transactionsList: List<Transaction>) {
        var filteredList = transactionsList

        filteredList = filteredList.filter { transaction ->
            when (uiState.value.filterByType) {
                AccountFilterByType.ALL_TRANSACTIONS -> true
                AccountFilterByType.MONEY_IN -> transaction.amount > 0
                AccountFilterByType.PAYMENT_SENT -> transaction.amount < 0
            }
        }

        val now = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LocalDate.now()
        } else {
            throw UnsupportedOperationException("This feature requires Android O or higher")
        }
        filteredList = filteredList.filter { transaction ->
            val transactionDate = Instant.ofEpochMilli(transaction.timestamp)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()

            when (uiState.value.filterByDate) {
                AccountFilterByDate.PAST_WEEK -> {
                    val weekAgo = now.minus(7, ChronoUnit.DAYS)
                    !transactionDate.isBefore(weekAgo)
                }

                AccountFilterByDate.PAST_MONTH -> {
                    val monthAgo = now.minus(30, ChronoUnit.DAYS)
                    !transactionDate.isBefore(monthAgo)
                }

                AccountFilterByDate.CUSTOM_PERIOD -> {
                    val startDate = uiState.value.filterByStartDate
                    val endDate = uiState.value.filterByEndDate
                    val startTime = parseDateStringToMillis(startDate.text.toString()) ?: 0L
                    val endTime = parseDateStringToMillis(endDate.text.toString()) ?: Long.MAX_VALUE
                    transaction.timestamp in startTime..endTime
                }
            }
        }

        val minAmount: Double = (uiState.value.filterByMinAmount.text.toString()).toDouble()
        val maxAmount: Double = (uiState.value.filterByMaxAmount.text.toString()).toDouble()

        filteredList = filteredList.filter { transaction ->
            minAmount.let { transaction.amount >= it } &&
                maxAmount.let { transaction.amount <= it }
        }

        filteredList = when (uiState.value.sortDirection) {
            AccountSortByAmount.ASCENDING -> filteredList.sortedBy { it.amount }
            AccountSortByAmount.DESCENDING -> filteredList.sortedByDescending { it.amount }
        }

        when (uiState.value.filterByDate) {
            AccountFilterByDate.CUSTOM_PERIOD -> {
                val startDate = uiState.value.filterByStartDate.text
                val endDate = uiState.value.filterByEndDate.text
                val dateParameter = context.getString(
                    R.string.date_range_format,
                    startDate,
                    endDate
                )
                accountFilterSessionRepository.setAccountFilter(
                    accountFilter = AccountFilter(
                        transactionType = uiState.value.filterByType,
                        transactionDate = dateParameter,
                        transactionAmount = context.getString(
                            R.string.amount_range_format,
                            uiState.value.filterByMinAmount.text,
                            uiState.value.filterByMaxAmount.text
                        ),
                        transactionSortDirection = uiState.value.sortDirection,
                        transactionsList = filteredList,
                    )
                )
            }

            else -> {
                accountFilterSessionRepository.setAccountFilter(
                    accountFilter = AccountFilter(
                        transactionType = uiState.value.filterByType,
                        transactionDate = uiState.value.filterByDate.toString(),
                        transactionAmount = context.getString(
                            R.string.amount_range_format,
                            uiState.value.filterByMinAmount.text,
                            uiState.value.filterByMaxAmount.text
                        ),
                        transactionSortDirection = uiState.value.sortDirection,
                        transactionsList = filteredList,
                    )
                )
            }
        }
    }

    private fun parseDateStringToMillis(dateString: String?): Long? {
        when {
            dateString.isNullOrBlank() -> return null
            else -> {
                return try {
                    val date = SIMPLE_DATE_FORMAT.parse(dateString)
                    date?.time
                } catch (e: ParseException) {
                    null
                }
            }
        }
    }

    companion object {
        @SuppressLint("NewApi")
        val DATE_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

        @SuppressLint("ConstantLocale")
        val SIMPLE_DATE_FORMAT: java.text.SimpleDateFormat =
            java.text.SimpleDateFormat("yyyy-MM-dd", getDefault())
    }
}
