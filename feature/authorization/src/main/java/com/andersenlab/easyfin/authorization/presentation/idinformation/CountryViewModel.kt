package com.andersenlab.easyfin.authorization.presentation.idinformation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andersenlab.easyfin.authorization.data.cache_manager.CountryCacheManager
import com.andersenlab.easyfin.authorization.domain.model.Country
import com.andersenlab.easyfin.authorization.domain.usecase.GetCountryUseCase
import com.andersenlab.easyfin.core.domain.model.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountryViewModel @Inject constructor(
    private val getCountryUseCase: GetCountryUseCase,
    private val countryCacheManager: CountryCacheManager,
) : ViewModel() {

    private val _countries = MutableStateFlow<List<Country>>(emptyList())
    val countries: StateFlow<List<Country>> = _countries

    fun fetchCountries() {
        viewModelScope.launch {
            when (val countryList = getCountryUseCase()) {
                is Result.Success -> _countries.emit(countryList.data)
                is Result.Error -> _countries.emit(listOf())
            }
        }
    }

    fun clearCache() {
        viewModelScope.launch {
            countryCacheManager.clearCachedCountries()
        }
    }
}
