package com.andersenlab.easyfin.account.impl.presentation.newstatement

import BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class NewAccountStatementViewModel @Inject constructor() :
    BaseViewModel<NewAccountStatementState, NewAccountStatementEvent, NewAccountStatementEffect>() {
    override fun produceInitialState(): NewAccountStatementState = NewAccountStatementState()

    override fun handleEvent(event: NewAccountStatementEvent, state: NewAccountStatementState) {
        when (event) {
            NewAccountStatementEvent.OnNavigateBackButton -> sendEffect(NewAccountStatementEffect.NavigateBack)
            NewAccountStatementEvent.OnFilterButton -> sendEffect(NewAccountStatementEffect.NavigateOnFilter)
        }
    }
}
