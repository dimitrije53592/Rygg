package com.beyondperception.rygg.feature.map.ui.wrapper

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.beyondperception.rygg.feature.map.ui.screen.RouteFollowingScreen
import com.beyondperception.rygg.feature.map.ui.screen.RouteFollowingScreenParams
import com.beyondperception.rygg.feature.map.ui.viewmodel.RouteFollowingViewModel

@Composable
fun RouteFollowingWrapper(
    onExit: () -> Unit,
    viewModel: RouteFollowingViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RouteFollowingScreen(
        params = RouteFollowingScreenParams(
            uiState = uiState,
            onLocationChange = viewModel::onLocationChange,
            setFreeLook = viewModel::setFreeLook,
            setPendingRebearing = viewModel::setPendingRebearing,
            startPreview = viewModel::startPreview,
            onPreviewFinished = viewModel::onPreviewFinished,
            onToggleWaypoints = viewModel::onToggleWaypoints,
            onExit = onExit
        )
    )
}
