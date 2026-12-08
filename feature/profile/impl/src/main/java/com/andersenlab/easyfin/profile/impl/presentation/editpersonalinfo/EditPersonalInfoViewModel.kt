package com.andersenlab.easyfin.profile.impl.presentation.editpersonalinfo

import BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class EditPersonalInfoViewModel @Inject constructor() :
    BaseViewModel<EditPersonalInfoState, EditPersonalInfoEvent, EditPersonalInfoEffect>() {

    override fun produceInitialState(): EditPersonalInfoState = EditPersonalInfoState()

    override fun handleEvent(event: EditPersonalInfoEvent, state: EditPersonalInfoState) {
        TODO("Not yet implemented")
    }
}
