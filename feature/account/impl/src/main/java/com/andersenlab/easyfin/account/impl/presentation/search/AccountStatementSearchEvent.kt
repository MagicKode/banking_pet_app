package com.andersenlab.easyfin.account.impl.presentation.search

internal sealed interface AccountStatementSearchEvent {
    data class SearchQueryChanged(val query: String) : AccountStatementSearchEvent
    data object BackClicked : AccountStatementSearchEvent
    data object GenerateClicked : AccountStatementSearchEvent
    data object OnLoadPage : AccountStatementSearchEvent
    data class FromFilterChipsListDelete(val filterName: String) : AccountStatementSearchEvent
}
