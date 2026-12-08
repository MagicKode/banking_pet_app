package com.andersenlab.easyfin.account.impl.presentation.accountFilter

import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByDate
import com.andersenlab.easyfin.account.impl.domain.model.AccountFilterByType
import com.andersenlab.easyfin.account.impl.domain.model.AccountSortByAmount
import java.time.LocalDate

internal sealed interface AccountFilterEvent {
    data object OnNavigateBackButton : AccountFilterEvent
    data object OnApplyButton : AccountFilterEvent
    data class OnChangeType(val newType: AccountFilterByType) : AccountFilterEvent
    data class OnChangeDate(val newDate: AccountFilterByDate) : AccountFilterEvent
    data object OnDataPickerIsActive : AccountFilterEvent
    data object OnDateFieldIsActive : AccountFilterEvent
    data class OnChooseDateFrom(val newDateFrom: LocalDate) : AccountFilterEvent
    data class OnChooseDateTo(val newDateTo: LocalDate) : AccountFilterEvent
    data object OnClickCalendarDateFrom : AccountFilterEvent
    data object OnClickCalendarDateTo : AccountFilterEvent
    data class OnChangeMinAmount(val minAmount: String) : AccountFilterEvent
    data class OnChangeMaxAmount(val maxAmount: String) : AccountFilterEvent
    data class OnIsActive(val isActive: Boolean) : AccountFilterEvent
    data class OnChangeSortAmount(val newSortAmount: AccountSortByAmount) : AccountFilterEvent
}
