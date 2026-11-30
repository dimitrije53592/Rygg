package com.beyondperception.rygg.feature.map.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOff
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggTheme
import com.beyondperception.rygg.core.ui.utils.rememberRyggHaptics

@Composable
internal fun WaypointsToggleButton(
    visible: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = rememberRyggHaptics()
    MapControlButton(
        onClick = {
            haptics.toggle(!visible)
            onClick()
        },
        modifier = modifier
    ) {
        Icon(
            imageVector = if (visible) Icons.Outlined.Place else Icons.Outlined.LocationOff,
            contentDescription = stringResource(
                if (visible) R.string.map_hide_waypoints else R.string.map_show_waypoints
            ),
            tint = RyggTheme.getColor(if (visible) RyggColor.BrandGreen else RyggColor.TextSecondary),
            modifier = Modifier.size(RyggTheme.dimens.iconSize24)
        )
    }
}
