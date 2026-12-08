package com.andersenlab.easyfin.core

import com.andersenlab.easyfin.core.presentation.validators.PeselValidatorImpl
import org.junit.Test
import org.junit.Assert.*

class PeselValidatorUnitTest {

    val peselValidator = PeselValidatorImpl()

    @Test
    fun `correct PESEL returns true`() {
        assertTrue(peselValidator.isValid("81010200141"))
    }

    @Test
    fun `presence of non-number characters returns false`() {
        assertFalse(peselValidator.isValid("8101020014A"))
    }

    @Test
    fun `incorrect control digit returns false`() {
        assertFalse(peselValidator.isValid("81010200142"))
    }

    @Test
    fun `incorrect date (31feb) with correctly calculated control digit returns false`() {
        assertFalse(peselValidator.isValid("81023100142"))
    }
}
