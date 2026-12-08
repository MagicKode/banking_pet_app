package com.andersenlab.easyfin.core.presentation.validators

import javax.inject.Inject

@PeselValidatorQualifier
class PeselValidatorImpl @Inject constructor() : Validator<String, Boolean> {

    override fun isValid(value: String): Boolean {
        if (value.length != 11 || !value.all { it.isDigit() }) {
            return false
        }

        val yearPart = value.substring(0, 2).toInt()
        val monthPart = value.substring(2, 4).toInt()
        val dayPart = value.substring(4, 6).toInt()

        val century = getCenturyFromMonth(monthPart) ?: return false
        val month = (monthPart % 20)
        val year = century + yearPart

        if (!isValidDate(year, month, dayPart)) return false

        val weights = intArrayOf(1, 3, 7, 9, 1, 3, 7, 9, 1, 3)
        val controlDigit = calculateControlDigit(value, weights)

        return controlDigit == value.last().toString().toInt()
    }

    private fun getCenturyFromMonth(monthPart: Int): Int? {
        return when (monthPart) {
            in 1..12 -> 1900
            in 21..32 -> 2000
            in 41..52 -> 2100
            in 61..72 -> 2200
            in 81..92 -> 1800
            else -> null
        }
    }

    private fun isValidDate(year: Int, month: Int, day: Int): Boolean {
        if (month !in 1..12 || day !in 1..31) return false

        val daysInMonth = when (month) {
            1, 3, 5, 7, 8, 10, 12 -> 31
            4, 6, 9, 11 -> 30
            2 -> if (isLeapYear(year)) 29 else 28
            else -> return false
        }
        return day <= daysInMonth
    }

    private fun isLeapYear(year: Int): Boolean {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
    }

    private fun calculateControlDigit(pesel: String, weights: IntArray): Int {
        val checksum = pesel.substring(0, 10)
            .map { it.toString().toInt() }
            .zip(weights.toList()) { digit, weight -> digit * weight }
            .sum() % 10
        return (10 - checksum) % 10
    }
}
