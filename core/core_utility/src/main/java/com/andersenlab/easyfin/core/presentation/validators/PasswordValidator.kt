package com.andersenlab.easyfin.core.presentation.validators

import com.andersenlab.easyfin.core.RegexPatterns.LATIN_CHARS
import com.andersenlab.easyfin.core.RegexPatterns.SPECIAL_CHARS
import javax.inject.Inject

@PasswordValidatorQualifier
class PasswordValidator @Inject constructor() : Validator<String, PasswordRequirements> {

    override fun isValid(password: String): PasswordRequirements {
        val hasNumber = password.any { it.isDigit() }
        val hasUppercase = password.any { it.isUpperCase() }
        val hasLowercase = password.any { it.isLowerCase() }
        val hasSpecialChar = password.any { SPECIAL_CHARS.contains(it) }
        val hasOnlyLatin = password.isNotEmpty() && password.all {
            if (it.isLetter()) it.toString().matches(LATIN_CHARS.toRegex()) else true
        }
        val isValidLength = password.length in 8..22

        val hasLowDiversity = calculateDiversity(password) < 3
        val hasCommonPattern = containsCommonPattern(password) || containsRepeatingPattern(password)
        val hasExcessiveRepetition = containsExcessiveRepetition(password)

        val meetsBasicRequirements = hasNumber &&
            hasUppercase &&
            hasLowercase &&
            hasSpecialChar &&
            hasOnlyLatin &&
            isValidLength

        val isStrong = meetsBasicRequirements &&
            !hasLowDiversity &&
            !hasCommonPattern &&
            !hasExcessiveRepetition

        val isWeak = meetsBasicRequirements && !isStrong

        return PasswordRequirements(
            hasNumber = hasNumber,
            hasUppercase = hasUppercase,
            hasLowercase = hasLowercase,
            hasSpecialChar = hasSpecialChar,
            hasOnlyLatin = hasOnlyLatin,
            isValidLength = isValidLength,
            isPasswordWeak = isWeak,
            isPasswordStrong = isStrong
        )
    }

    private fun calculateDiversity(password: String): Int {
        return listOf(
            password.any { it.isDigit() },
            password.any { it.isUpperCase() },
            password.any { it.isLowerCase() },
            password.any { SPECIAL_CHARS.contains(it) }
        ).count { it }
    }

    private fun containsCommonPattern(password: String): Boolean {
        val commonPatterns = listOf("1234", "abcd", "password", "qwerty", "1111")
        return commonPatterns.any { password.contains(it, ignoreCase = true) }
    }

    private fun containsExcessiveRepetition(password: String): Boolean {
        return password.groupingBy { it }.eachCount().values.any { it > 4 }
    }

    private fun containsRepeatingPattern(password: String): Boolean {
        for (length in 2..4) {
            for (i in 0..password.length - length * 2) {
                val pattern = password.substring(i, i + length)
                val nextChars = password.substring(i + length, i + length * 2)
                if (pattern == nextChars) {
                    return true
                }
            }
        }
        return false
    }
}
