package com.andersenlab.easyfin.authorization.presentation.residentialaddress.state

interface ResidentialAddressEvents {
    fun onPostcodeUpdated(newPostcode: String)
    fun onStreetNameUpdated(newStreetName: String)
    fun onBuildingNumberUpdated(newBuildingNumber: String)
    fun onApartmentNumberUpdated(newApartmentNumber: String)
    fun onCityUpdated(newCity: String)
    fun updateUserData()
}
