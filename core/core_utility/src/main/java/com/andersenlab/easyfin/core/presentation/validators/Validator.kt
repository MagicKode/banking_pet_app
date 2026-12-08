package com.andersenlab.easyfin.core.presentation.validators

interface Validator<I, O> {
    fun isValid(value: I): O
}
