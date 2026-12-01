package com.beyondperception.rygg.core.units

import android.content.res.Resources
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalResources
import com.beyondperception.rygg.R
import java.util.Locale
import kotlin.math.roundToInt

class UnitFormatter(
    private val resources: Resources,
    val system: MeasurementSystem
) {
    fun distance(meters: Double): String = when (system) {
        MeasurementSystem.METRIC -> resources.getString(R.string.unit_distance_km, decimal(meters / METERS_PER_KM))
        MeasurementSystem.IMPERIAL -> resources.getString(R.string.unit_distance_mi, decimal(meters / METERS_PER_MILE))
    }

    fun elevation(meters: Double): String = when (system) {
        MeasurementSystem.METRIC -> resources.getString(R.string.unit_elevation_m, whole(meters))
        MeasurementSystem.IMPERIAL -> resources.getString(R.string.unit_elevation_ft, whole(meters * FEET_PER_METER))
    }

    fun ascent(meters: Double): String = resources.getString(R.string.unit_ascent, elevation(meters))

    fun speed(metersPerSecond: Double): String = when (system) {
        MeasurementSystem.METRIC -> resources.getString(R.string.unit_speed_kmh, decimal(metersPerSecond * MPS_TO_KMH))
        MeasurementSystem.IMPERIAL -> resources.getString(R.string.unit_speed_mph, decimal(metersPerSecond * MPS_TO_MPH))
    }

    fun distanceParts(meters: Double): Quantity = when (system) {
        MeasurementSystem.METRIC -> Quantity(decimal(meters / METERS_PER_KM), resources.getString(R.string.unit_symbol_km))
        MeasurementSystem.IMPERIAL -> Quantity(decimal(meters / METERS_PER_MILE), resources.getString(R.string.unit_symbol_mi))
    }

    fun elevationParts(meters: Double): Quantity = when (system) {
        MeasurementSystem.METRIC -> Quantity(whole(meters), resources.getString(R.string.unit_symbol_m))
        MeasurementSystem.IMPERIAL -> Quantity(whole(meters * FEET_PER_METER), resources.getString(R.string.unit_symbol_ft))
    }

    fun speedParts(metersPerSecond: Double): Quantity = when (system) {
        MeasurementSystem.METRIC -> Quantity(decimal(metersPerSecond * MPS_TO_KMH), resources.getString(R.string.unit_symbol_kmh))
        MeasurementSystem.IMPERIAL -> Quantity(decimal(metersPerSecond * MPS_TO_MPH), resources.getString(R.string.unit_symbol_mph))
    }

    fun fileSize(bytes: Long): String {
        val megabytes = bytes / BYTES_PER_MEGABYTE
        return if (megabytes >= MEGABYTES_PER_GIGABYTE) {
            resources.getString(R.string.unit_size_gb, decimal(megabytes / MEGABYTES_PER_GIGABYTE))
        } else {
            resources.getString(R.string.unit_size_mb, scaled(megabytes))
        }
    }

    fun fileSizeParts(bytes: Long): Quantity {
        val megabytes = bytes / BYTES_PER_MEGABYTE
        return if (megabytes >= MEGABYTES_PER_GIGABYTE) {
            Quantity(decimal(megabytes / MEGABYTES_PER_GIGABYTE), resources.getString(R.string.unit_symbol_gb))
        } else {
            Quantity(scaled(megabytes), resources.getString(R.string.unit_symbol_mb))
        }
    }

    fun areaParts(squareMeters: Double): Quantity {
        val value = when (system) {
            MeasurementSystem.METRIC -> squareMeters / SQUARE_METERS_PER_SQUARE_KM
            MeasurementSystem.IMPERIAL -> squareMeters / SQUARE_METERS_PER_SQUARE_MILE
        }
        val unit = when (system) {
            MeasurementSystem.METRIC -> R.string.unit_symbol_km2
            MeasurementSystem.IMPERIAL -> R.string.unit_symbol_mi2
        }
        return Quantity(scaled(value), resources.getString(unit))
    }

    private fun scaled(value: Double): String = if (value < SMALL_QUANTITY) decimal(value) else whole(value)

    private fun decimal(value: Double): String = String.format(Locale.getDefault(), "%.1f", value)

    private fun whole(value: Double): String = String.format(Locale.getDefault(), "%,d", value.roundToInt())
}

// Number and unit kept apart so the unit can be set smaller beside the figure.
data class Quantity(
    val value: String,
    val unit: String? = null
)

@Composable
fun rememberUnitFormatter(): UnitFormatter {
    val resources = LocalResources.current
    val system = LocalMeasurementSystem.current
    return remember(resources, system) { UnitFormatter(resources, system) }
}

val LocalMeasurementSystem = staticCompositionLocalOf { MeasurementSystem.METRIC }
