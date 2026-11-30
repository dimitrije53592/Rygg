package com.beyondperception.rygg.feature.map.ui.wrapper

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.beyondperception.rygg.feature.map.ui.screen.MapScreen
import com.beyondperception.rygg.feature.map.ui.screen.MapScreenParams
import com.beyondperception.rygg.feature.map.ui.viewmodel.MapViewModel

@Composable
fun MapWrapper(
    onStartFollow: (Long) -> Unit,
    onOpenProfile: () -> Unit,
    onOpenOfflineMaps: () -> Unit,
    onDownloadMap: (Long) -> Unit,
    viewModel: MapViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MapScreen(
        params = MapScreenParams(
            styleUrl = uiState.styleUrl,
            routes = uiState.routes,
            focusEntryId = uiState.focusEntryId,
            focusRegionBounds = uiState.focusRegionBounds,
            offlineRegions = uiState.offlineRegions,
            isOnline = uiState.isOnline,
            waypointsVisible = uiState.waypointsVisible,
            waypointSize = uiState.waypointSize,
            offlineCoveragePromptDismissed = uiState.offlineCoveragePromptDismissed,
            onFocusRoute = viewModel::onFocusRoute,
            onToggleWaypoints = viewModel::onToggleWaypoints,
            onDismissOfflineCoveragePrompt = viewModel::onDismissOfflineCoveragePrompt,
            onStartFollow = onStartFollow,
            onOpenProfile = onOpenProfile,
            onOpenOfflineMaps = onOpenOfflineMaps,
            onDownloadMap = onDownloadMap
        )
    )
}
