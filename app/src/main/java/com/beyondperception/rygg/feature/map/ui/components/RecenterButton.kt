package com.beyondperception.rygg.feature.map.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggTheme

@Composable
internal fun RecenterButton(
    isLoading: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    MapControlButton(onClick = onClick, modifier = modifier) {
        if (isLoading) {
            CircularProgressIndicator(
                color = RyggTheme.getColor(RyggColor.BrandGreen),
                strokeWidth = RyggTheme.dimens.border2,
                modifier = Modifier.size(RyggTheme.dimens.iconSize24)
            )
        } else {
            Icon(
                imageVector = Icons.Outlined.MyLocation,
                contentDescription = stringResource(R.string.map_recenter),
                tint = RyggTheme.getColor(RyggColor.BrandGreen),
                modifier = Modifier.size(RyggTheme.dimens.iconSize24)
            )
        }
    }
}
