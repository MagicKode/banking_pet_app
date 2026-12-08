package com.andersenlab.easyfin.authorization.presentation.idinformation.state

interface IdInformationEvents {
    fun toggleDropdown()
    fun onDocumentUpdated(index: Int)
    fun onIdNumberUpdated(idNumber: String)
    fun onCountryUpdated(selectedCountry: String)
    fun onDateUpdated(date: String, isIssueDate: Boolean)
    fun onCountrySearchQueryChanged(selectedCountry: String)
    fun onCheck(onContinue: () -> Unit)
    fun onCloseNotification()
}
