package com.andersenlab.easyfin.profile.impl.domain.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.andersenlab.easyfin.profile.impl.R

enum class MenuItem(
    @DrawableRes val iconRes: Int,
    @StringRes val titleRes: Int,
) {
    PERSONAL_DATA(R.drawable.ic_user, R.string.personal_data),
    CHANGE_PASSWORD(R.drawable.ic_change_pass, R.string.change_password),
    CHANGE_PASSCODE(R.drawable.ic_passcode, R.string.change_passcode),
    FAQ(R.drawable.ic_faq, R.string.faq),
    GENERAL_INFORMATION(R.drawable.ic_bank, R.string.general_information)
}
