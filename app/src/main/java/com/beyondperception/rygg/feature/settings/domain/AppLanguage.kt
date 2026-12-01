package com.beyondperception.rygg.feature.settings.domain

import androidx.annotation.StringRes
import com.beyondperception.rygg.R

enum class AppLanguage(val tag: String, @StringRes val labelRes: Int) {
    ENGLISH("en", R.string.settings_language_english),
    SERBIAN("sr", R.string.settings_language_serbian)
}
