package com.beyondperception.rygg.feature.map.domain

interface MapStyleSource {
    fun baseStyleUrl(): String

    fun offlinePackStyleUrl(): String
}
