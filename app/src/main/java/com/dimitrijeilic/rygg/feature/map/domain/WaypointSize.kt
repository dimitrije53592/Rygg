package com.dimitrijeilic.rygg.feature.map.domain

import androidx.annotation.StringRes
import com.dimitrijeilic.rygg.R

enum class WaypointSize(@StringRes val labelRes: Int) {
    SMALL(R.string.settings_waypoint_size_small),
    MEDIUM(R.string.settings_waypoint_size_medium),
    LARGE(R.string.settings_waypoint_size_large)
}
