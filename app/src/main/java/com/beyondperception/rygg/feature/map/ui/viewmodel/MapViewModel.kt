package com.beyondperception.rygg.feature.map.ui.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.beyondperception.rygg.core.gpx.model.GeoPoint
import com.beyondperception.rygg.core.gpx.model.RouteFileContent
import com.beyondperception.rygg.core.gpx.model.Waypoint
import com.beyondperception.rygg.core.network.ConnectivityObserver
import com.beyondperception.rygg.feature.library.data.GpxFileEntryRepository
import com.beyondperception.rygg.feature.library.domain.GpxFileEntry
import com.beyondperception.rygg.feature.map.data.RouteOverviewRepository
import com.beyondperception.rygg.feature.map.domain.MapStyleSource
import com.beyondperception.rygg.feature.map.domain.RouteOverlay
import com.beyondperception.rygg.feature.map.domain.WaypointSize
import com.beyondperception.rygg.feature.offline.data.OfflineRegionRepository
import com.beyondperception.rygg.feature.offline.domain.RegionBounds
import com.beyondperception.rygg.feature.offline.domain.RegionStatus
import com.beyondperception.rygg.feature.settings.data.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.beyondperception.rygg.core.navigation.Map as MapRoute

@HiltViewModel
class MapViewModel @Inject constructor(
    private val gpxFileEntryRepository: GpxFileEntryRepository,
    private val routeOverviewRepository: RouteOverviewRepository,
    private val offlineRegionRepository: OfflineRegionRepository,
    private val settingsRepository: SettingsRepository,
    connectivityObserver: ConnectivityObserver,
    mapStyleSource: MapStyleSource,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val styleUrl = mapStyleSource.baseStyleUrl()
    private val route = savedStateHandle.toRoute<MapRoute>()
    private val focusEntryId = route.entryId
    private val focusRegionBounds = MutableStateFlow<RegionBounds?>(null)

    // Only the route the user is looking at gets its full .gpx parsed; the rest draw from cached
    // simplified overviews, so the map stays fast with a large library.
    private val detailedRouteId = MutableStateFlow(focusEntryId)
    private val overviewCache = mutableMapOf<Long, CachedOverview>()
    private var detailedCache: CachedContent? = null

    init {
        // Pull the focused route's full .gpx so it upgrades from the simplified fallback.
        focusEntryId?.let { id ->
            viewModelScope.launch { gpxFileEntryRepository.ensureRouteFileDownloaded(id) }
        }
        route.offlineRegionId?.let { id ->
            viewModelScope.launch { focusRegionBounds.value = offlineRegionRepository.region(id)?.bounds }
        }
    }

    private val completedRegionBounds = offlineRegionRepository.observeRegions()
        .map { regions -> regions.filter { it.status == RegionStatus.Complete }.map { it.bounds } }
        .distinctUntilChanged()

    private val regions = combine(focusRegionBounds, completedRegionBounds) { focus, completed ->
        Regions(focus, completed)
    }

    private val mapPreferences = combine(
        settingsRepository.waypointsVisible,
        settingsRepository.waypointSize,
        settingsRepository.offlineCoveragePromptDismissed
    ) { visible, size, coveragePromptDismissed ->
        MapPreferences(visible, size, coveragePromptDismissed)
    }

    val uiState: StateFlow<MapUiState> =
        combine(
            gpxFileEntryRepository.observeGpxFileEntries(),
            detailedRouteId,
            regions,
            mapPreferences,
            connectivityObserver.observeNetwork()
        ) { entries, detailedId, regions, preferences, network ->
            MapUiState(
                styleUrl = styleUrl,
                routes = entries.map { entry ->
                    if (entry.id == detailedId) entry.toDetailedOverlay() else entry.toOverviewOverlay()
                },
                focusEntryId = focusEntryId,
                focusRegionBounds = regions.focus,
                offlineRegions = regions.completed,
                isOnline = network.isOnline,
                waypointsVisible = preferences.waypointsVisible,
                waypointSize = preferences.waypointSize,
                offlineCoveragePromptDismissed = preferences.offlineCoveragePromptDismissed
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = MapUiState(styleUrl = styleUrl, focusEntryId = focusEntryId)
        )

    fun onFocusRoute(id: Long) {
        detailedRouteId.value = id
    }

    fun onDismissOfflineCoveragePrompt() {
        viewModelScope.launch { settingsRepository.setOfflineCoveragePromptDismissed() }
    }

    fun onToggleWaypoints() {
        viewModelScope.launch { settingsRepository.setWaypointsVisible(!uiState.value.waypointsVisible) }
    }

    private suspend fun GpxFileEntry.toOverviewOverlay(): RouteOverlay {
        val cached = overviewCache[id]
        val paths = if (cached != null && cached.contentHash == contentHash && cached.fileName == fileName) {
            cached.paths
        } else {
            routeOverviewRepository.loadOverview(this).also {
                overviewCache[id] = CachedOverview(contentHash, fileName, it)
            }
        }
        return toOverlay(paths = paths, waypoints = emptyList())
    }

    private suspend fun GpxFileEntry.toDetailedOverlay(): RouteOverlay {
        val cached = detailedCache
        // Key on fileName too: a .gpx download changes fileName without bumping updatedAt.
        val content = if (cached != null && cached.id == id && cached.updatedAt == updatedAt && cached.fileName == fileName) {
            cached.content
        } else {
            gpxFileEntryRepository.loadRouteContent(this).also {
                detailedCache = CachedContent(id, updatedAt, fileName, it)
            }
        }
        return toOverlay(paths = content.paths, waypoints = content.waypoints)
    }

    private fun GpxFileEntry.toOverlay(paths: List<List<GeoPoint>>, waypoints: List<Waypoint>) = RouteOverlay(
        id = id,
        name = name,
        discipline = discipline,
        paths = paths,
        start = paths.firstOrNull { it.isNotEmpty() }?.first(),
        distanceMeters = distanceMeters,
        ascentMeters = ascentMeters,
        descentMeters = descentMeters,
        pointCount = pointCount,
        waypoints = waypoints
    )
}

private data class Regions(
    val focus: RegionBounds?,
    val completed: List<RegionBounds>
)

private data class MapPreferences(
    val waypointsVisible: Boolean,
    val waypointSize: WaypointSize,
    val offlineCoveragePromptDismissed: Boolean
)

private data class CachedOverview(
    val contentHash: String,
    val fileName: String,
    val paths: List<List<GeoPoint>>
)

private data class CachedContent(
    val id: Long,
    val updatedAt: Long,
    val fileName: String,
    val content: RouteFileContent
)

data class MapUiState(
    val styleUrl: String,
    val routes: List<RouteOverlay> = emptyList(),
    val focusEntryId: Long? = null,
    val focusRegionBounds: RegionBounds? = null,
    val offlineRegions: List<RegionBounds> = emptyList(),
    val isOnline: Boolean = true,
    val waypointsVisible: Boolean = true,
    val waypointSize: WaypointSize = WaypointSize.MEDIUM,
    val offlineCoveragePromptDismissed: Boolean = false
)
