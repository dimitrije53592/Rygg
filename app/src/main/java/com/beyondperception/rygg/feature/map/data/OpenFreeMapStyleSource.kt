package com.beyondperception.rygg.feature.map.data

import com.beyondperception.rygg.core.ui.utils.RouteShareLinks
import com.beyondperception.rygg.feature.map.domain.MapStyleSource
import javax.inject.Inject

class OpenFreeMapStyleSource @Inject constructor() : MapStyleSource {
    override fun baseStyleUrl(): String = "asset://map/rygg-outdoor.json"

    override fun offlinePackStyleUrl(): String = "${RouteShareLinks.BASE}/map/rygg-outdoor.json"
}
