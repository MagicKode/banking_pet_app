package com.andersenlab.easyfin.core.di

import com.andersenlab.easyfin.core.presentation.validators.PasswordRequirements
import com.andersenlab.easyfin.core.presentation.validators.PasswordValidator
import com.andersenlab.easyfin.core.presentation.validators.PasswordValidatorQualifier
import com.andersenlab.easyfin.core.presentation.validators.PeselValidatorImpl
import com.andersenlab.easyfin.core.presentation.validators.PeselValidatorQualifier
import com.andersenlab.easyfin.core.presentation.validators.Validator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object ValidatorModule {

    @Provides
    @PasswordValidatorQualifier
    fun providePasswordValidator(): Validator<String, PasswordRequirements> {
        return PasswordValidator()
    }

    @Provides
    @PeselValidatorQualifier
    fun providePeselValidator(): Validator<String, Boolean> {
        return PeselValidatorImpl()
    }
}
