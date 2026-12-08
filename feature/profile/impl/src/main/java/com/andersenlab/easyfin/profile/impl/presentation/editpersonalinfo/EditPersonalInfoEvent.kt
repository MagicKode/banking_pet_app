package com.andersenlab.easyfin.profile.impl.presentation.editpersonalinfo

internal sealed interface EditPersonalInfoEvent {
    data object OnNavigateBackButton : EditPersonalInfoEvent
    data object OnSaveButton : EditPersonalInfoEvent
    data class OnFirstNameUpdated(val firstName: String) : EditPersonalInfoEvent
    data class OnMiddleNameUpdated(val middleName: String) : EditPersonalInfoEvent
    data class OnLastNameUpdated(val lastName: String) : EditPersonalInfoEvent
    data class OnDateOfBirthUpdated(val dateOfBirth: String) : EditPersonalInfoEvent
    data class OnPeselUpdated(val pesel: String) : EditPersonalInfoEvent

}
