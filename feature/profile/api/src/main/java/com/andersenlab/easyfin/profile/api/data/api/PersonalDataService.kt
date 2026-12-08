package com.andersenlab.easyfin.profile.api.data.api

import com.andersenlab.easyfin.core.data.network.model.ApiResult
import com.andersenlab.easyfin.profile.api.data.model.PersonalDataResponse
import retrofit2.http.GET
import retrofit2.http.Path

internal interface PersonalDataService {

    @GET("user-service/api/v1/clients/personal-data/{pesel}")
    suspend fun getPersonalData(
        @Path("pesel") pesel: String
    ): ApiResult<PersonalDataResponse>
}
