package com.andersenlab.easyfin.core

object RegexPatterns {
    const val EMAIL = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    const val PHONE = "^[0-9]$"
    const val POSTCODE = "^\\d{1,9}\$|^\\d{1,5}-\\d{1,4}$"
    const val BUILDING_APARTMENT_IDENTIFIER = "^[A-Za-z0-9\\-/]{1,5}$"
    const val CITY = "^[A-Za-zĄąĆćĘęŁłŃńÓóŚśŹźŻż\\s-']{1,168}$"
    const val STREET = "^[A-Za-z0-9\\-\\.\\s]*$"
    const val SPECIAL_CHARS = "!#$%&'*+/=?^_`{|}~"
    const val LATIN_CHARS = "^[a-zA-Z]{1,50}$"
    const val NAME = "^[a-zA-Z'-]{1,50}$"
    const val UPPERCASE_LATIN_NUMBERS = "^[A-Z0-9]+$"
    const val PASSPORT_ID = "^[A-Z0-9]{9}$"
    const val COUNTRY = "^[a-zA-Z'\\- ]*$"
    const val PASSWORD = """^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&#=/^+÷×€£¥₩:;'",()_\-~])[A-Za-z\d@$!%*?&#=/^+÷×€£¥₩:;'",()_\-~]{8,22}$"""
}
