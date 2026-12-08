package com.andersenlab.easyfin.core

import com.andersenlab.easyfin.core.presentation.validators.PasswordValidator
import org.junit.Test
import org.junit.Assert.*

class PasswordValidatorUnitTest {

    private val passwordValidator = PasswordValidator()

    @Test
    fun `is containsNumber check correct`() {
        assertTrue(passwordValidator.isValid("1").hasNumber)
        assertTrue(passwordValidator.isValid("1f").hasNumber)
        assertFalse(passwordValidator.isValid("f").hasNumber)
    }

    @Test
    fun `is containsUppercase check correct`() {
        assertTrue(passwordValidator.isValid("F").hasUppercase)
        assertTrue(passwordValidator.isValid("Ff").hasUppercase)
        assertFalse(passwordValidator.isValid("f").hasUppercase)
    }

    @Test
    fun `is containsLowercase check correct`() {
        assertTrue(passwordValidator.isValid("f").hasLowercase)
        assertTrue(passwordValidator.isValid("Ff").hasLowercase)
        assertFalse(passwordValidator.isValid("F").hasLowercase)
    }

    @Test
    fun `is containsSpecialChar check correct`() {
        assertTrue(passwordValidator.isValid("#").hasSpecialChar)
        assertTrue(passwordValidator.isValid("f#").hasSpecialChar)
        assertFalse(passwordValidator.isValid("f").hasSpecialChar)
    }

    @Test
    fun `is containsOnlyLatin check correct`() {
        assertTrue(passwordValidator.isValid("f").hasOnlyLatin)
        assertFalse(passwordValidator.isValid("fя").hasOnlyLatin)
        assertFalse(passwordValidator.isValid("я").hasOnlyLatin)
    }

    @Test
    fun `is isValidLength check correct`() {
        assertTrue(passwordValidator.isValid("12345678").isValidLength)
        assertTrue(passwordValidator.isValid("1234567890ABCDEFghijk!").isValidLength)
        assertFalse(passwordValidator.isValid("f").isValidLength)
        assertFalse(passwordValidator.isValid("twenty_three characters").isValidLength)
    }

    @Test
    fun `is isPasswordWeak check correct`() {
        assertTrue(passwordValidator.isValid("1234_patternsF#$").isPasswordWeak)
        assertTrue(passwordValidator.isValid("55555_Repetetive!").isPasswordWeak)
        assertFalse(passwordValidator.isValid("fF1!_short").isPasswordWeak)
    }

    @Test
    fun `is isPasswordStrong check correct`() {
        assertTrue(passwordValidator.isValid("fF1!_long").isPasswordStrong)
    }
}
