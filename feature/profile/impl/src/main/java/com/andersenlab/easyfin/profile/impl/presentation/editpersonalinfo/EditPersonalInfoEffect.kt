package com.andersenlab.easyfin.profile.impl.presentation.editpersonalinfo

internal sealed interface EditPersonalInfoEffect {
    data object NavigateBack : EditPersonalInfoEffect
    data object SaveChanges: EditPersonalInfoEffect
}
