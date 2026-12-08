package com.andersenlab.easyfin.profile.impl.presentation.personaldata

import BaseViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.profile.api.domain.result.PersonalDataResult
import com.andersenlab.easyfin.profile.api.domain.usecase.GetPersonalDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class PersonalDataViewModel @Inject constructor(
    private val getPersonalDataUseCase: GetPersonalDataUseCase
) : BaseViewModel<PersonalDataState, PersonalDataEvent, PersonalDataEffect>() {

    override fun produceInitialState(): PersonalDataState {
        return PersonalDataState()
    }

    override fun handleEvent(event: PersonalDataEvent, state: PersonalDataState) {
        when (event) {
            is PersonalDataEvent.BackClicked -> {
                sendEffect(PersonalDataEffect.NavigateBack)
            }
            is PersonalDataEvent.SubgroupClicked -> {
                sendEffect(PersonalDataEffect.NavigateToSubgroup(event.subgroup))
            }
            is PersonalDataEvent.OnDismissErrorDialog -> {
                setState { copy(error = null) }
                sendEffect(PersonalDataEffect.NavigateBack)
            }
        }
    }
    init {
        fetchPersonalData()
    }
    private fun fetchPersonalData() {
        viewModelScope.launch {
            setState {
                copy(
                    isLoading = true,
                    error = null
                )
            }

            val pesel = "98031300000" // TODO: In the next task get pesel from encrypted DataStore

            val result = getPersonalDataUseCase(pesel)

            when (result) {
                is PersonalDataResult.Success -> {
                    setState {
                        copy(
                            personalData = result.data,
                            sections = providePersonalDataSection(result.data),
                            isLoading = false
                        )
                    }
                }
                is PersonalDataResult.Error -> {
                    setState {
                        copy(error = result.error, isLoading = false)
                    }
                }
            }
        }
    }
}
