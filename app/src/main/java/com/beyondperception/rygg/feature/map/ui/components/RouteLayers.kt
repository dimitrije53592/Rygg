package com.beyondperception.rygg.feature.map.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggTheme
import com.beyondperception.rygg.feature.auth.domain.Discipline
import com.beyondperception.rygg.feature.map.domain.RouteOverlay
import com.beyondperception.rygg.feature.map.domain.WaypointSize
import com.beyondperception.rygg.feature.map.ui.util.MapLabelFont
import com.beyondperception.rygg.feature.map.ui.util.PROP_ID
import com.beyondperception.rygg.feature.map.ui.util.PROP_NAME
import com.beyondperception.rygg.feature.map.ui.util.PROP_WAYPOINT_INDEX
import com.beyondperception.rygg.feature.map.ui.util.routeLineFeatures
import com.beyondperception.rygg.feature.map.ui.util.routeStartFeatures
import com.beyondperception.rygg.feature.map.ui.util.routeWaypointFeatures
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive
import org.maplibre.compose.expressions.dsl.asString
import org.maplibre.compose.expressions.dsl.const
import org.maplibre.compose.expressions.dsl.feature
import org.maplibre.compose.expressions.dsl.format
import org.maplibre.compose.expressions.dsl.image
import org.maplibre.compose.expressions.dsl.offset
import org.maplibre.compose.expressions.dsl.span
import org.maplibre.compose.expressions.value.SymbolAnchor
import org.maplibre.compose.layers.LineLayer
import org.maplibre.compose.layers.SymbolLayer
import org.maplibre.compose.sources.GeoJsonData
import org.maplibre.compose.sources.rememberGeoJsonSource
import org.maplibre.compose.util.ClickResult

@Composable
internal fun RouteLayers(
    routes: List<RouteOverlay>,
    focusedRouteId: Long?,
    showPins: Boolean = true,
    onPinClick: (Long) -> Unit = {},
    selectedWaypoint: SelectedWaypoint? = null,
    onWaypointClick: (SelectedWaypoint) -> Unit = {},
    showWaypoints: Boolean = true,
    waypointSize: WaypointSize = WaypointSize.MEDIUM
) {
    val allLines = remember(routes) { GeoJsonData.Features(routeLineFeatures(routes)) }
    val focusedLines = remember(routes, focusedRouteId) {
        GeoJsonData.Features(routeLineFeatures(routes.filter { it.id == focusedRouteId }))
    }
    val allLinesSource = rememberGeoJsonSource(allLines)
    val focusedLinesSource = rememberGeoJsonSource(focusedLines)

    LineLayer(
        id = "routes-base",
        source = allLinesSource,
        color = const(RyggTheme.getColor(RyggColor.MutedGray)),
        width = const(3.dp)
    )
    LineLayer(
        id = "routes-focused",
        source = focusedLinesSource,
        color = const(RyggTheme.getColor(RyggColor.BrandGreen)),
        width = const(5.dp)
    )

    // Waypoints of the focused route — shown on the map and while following (not gated by showPins).
    // Labels ignore collisions so every waypoint name stays readable; long names wrap.
    val focusedWaypoints = remember(routes, focusedRouteId, selectedWaypoint) {
        GeoJsonData.Features(routeWaypointFeatures(routes.filter { it.id == focusedRouteId }, hidden = selectedWaypoint))
    }
    val focusedWaypointsSource = rememberGeoJsonSource(focusedWaypoints)
    if (showWaypoints) SymbolLayer(
        id = "waypoints-focused",
        source = focusedWaypointsSource,
        iconImage = image(painterResource(R.drawable.ic_map_pin_waypoint)),
        iconSize = const(waypointSize.iconScale),
        iconAnchor = const(SymbolAnchor.Bottom),
        iconAllowOverlap = const(true),
        iconIgnorePlacement = const(true),
        textField = format(span(feature.get(PROP_NAME).asString())),
        textFont = MapLabelFont,
        textSize = const(waypointSize.textSize),
        textColor = const(RyggTheme.getColor(RyggColor.TextPrimary)),
        textHaloColor = const(RyggTheme.getColor(RyggColor.SurfaceElevated)),
        textHaloWidth = const(2.dp),
        textAnchor = const(SymbolAnchor.Top),
        textOffset = offset(0f.em, 0.5f.em),
        textAllowOverlap = const(true),
        textIgnorePlacement = const(true),
        onClick = { features ->
            val properties = features.firstOrNull()?.properties
            val routeId = properties?.get(PROP_ID)?.jsonPrimitive?.contentOrNull?.toLongOrNull()
            val index = properties?.get(PROP_WAYPOINT_INDEX)?.jsonPrimitive?.intOrNull
            if (routeId != null && index != null) onWaypointClick(SelectedWaypoint(routeId, index))
            ClickResult.Consume
        }
    )

    if (!showPins) return

    Discipline.entries.forEach { discipline ->
        val starts = remember(routes, discipline) {
            GeoJsonData.Features(routeStartFeatures(routes.filter { it.discipline == discipline }))
        }
        val startsSource = rememberGeoJsonSource(starts)
        SymbolLayer(
            id = "pins-${discipline.name}",
            source = startsSource,
            iconImage = image(painterResource(discipline.pinRes)),
            iconSize = const(0.7f),
            iconAnchor = const(SymbolAnchor.Bottom),
            iconAllowOverlap = const(true),
            textField = format(span(feature.get(PROP_NAME).asString())),
            textFont = MapLabelFont,
            textColor = const(RyggTheme.getColor(RyggColor.TextPrimary)),
            textHaloColor = const(RyggTheme.getColor(RyggColor.SurfaceElevated)),
            textHaloWidth = const(2.dp),
            textAnchor = const(SymbolAnchor.Top),
            textOffset = offset(0f.em, 0.6f.em),
            onClick = { features ->
                features.firstOrNull()
                    ?.properties
                    ?.get(PROP_ID)
                    ?.jsonPrimitive
                    ?.contentOrNull
                    ?.toLongOrNull()
                    ?.let(onPinClick)
                ClickResult.Consume
            }
        )
    }
}

private val WaypointSize.iconScale: Float
    get() = when (this) {
        WaypointSize.SMALL -> 0.45f
        WaypointSize.MEDIUM -> 0.6f
        WaypointSize.LARGE -> 0.8f
    }

private val WaypointSize.textSize: TextUnit
    get() = when (this) {
        WaypointSize.SMALL -> 10.sp
        WaypointSize.MEDIUM -> 12.sp
        WaypointSize.LARGE -> 16.sp
    }

private val Discipline.pinRes: Int
    get() = when (this) {
        Discipline.HIKE -> R.drawable.ic_map_pin_hike
        Discipline.RIDE -> R.drawable.ic_map_pin_bike
        Discipline.SKI -> R.drawable.ic_map_pin_ski
        Discipline.PADDLE -> R.drawable.ic_map_pin_paddle
    }
