package com.beyondperception.rygg.feature.library.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FiberManualRecord
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggShapes
import com.beyondperception.rygg.core.ui.theme.RyggTheme
import com.beyondperception.rygg.feature.library.domain.EntrySource
import com.beyondperception.rygg.feature.library.domain.SortMode

@Composable
internal fun LibraryListHeader(
    activityCount: Int,
    sortMode: SortMode,
    favoritesOnly: Boolean,
    selectedSource: EntrySource?,
    onToggleSort: () -> Unit,
    onToggleFavoritesFilter: () -> Unit,
    onCycleSourceFilter: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = RyggTheme.dimens.commonContentPadding20,
                vertical = RyggTheme.dimens.commonContentPadding8
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = pluralStringResource(R.plurals.library_activities, activityCount, activityCount),
            style = RyggTheme.textStyles.trackedLabel,
            color = RyggTheme.getColor(RyggColor.TextSecondary)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(RyggTheme.dimens.commonSpacing12)
        ) {
            SortToggle(sortMode = sortMode, onClick = onToggleSort)
            SourceFilterToggle(selectedSource = selectedSource, onClick = onCycleSourceFilter)
            FavoritesFilterToggle(active = favoritesOnly, onClick = onToggleFavoritesFilter)
        }
    }
}

@Composable
private fun SourceFilterToggle(
    selectedSource: EntrySource?,
    onClick: () -> Unit
) {
    val icon: ImageVector = when (selectedSource) {
        null -> Icons.Outlined.FilterList
        EntrySource.IMPORTED -> Icons.Outlined.FileDownload
        EntrySource.RECORDED -> Icons.Default.FiberManualRecord
    }
    ToggleTarget(onClick = onClick) {
        Icon(
            imageVector = icon,
            contentDescription = stringResource(R.string.library_source_filter),
            tint = if (selectedSource != null) {
                RyggTheme.getColor(RyggColor.BrandGreen)
            } else {
                RyggTheme.getColor(RyggColor.TextSecondary)
            },
            modifier = Modifier.size(RyggTheme.dimens.iconSize24)
        )
    }
}

@Composable
private fun SortToggle(
    sortMode: SortMode,
    onClick: () -> Unit
) {
    val isName = sortMode == SortMode.NAME
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(RyggTheme.dimens.radius8))
            .clickable { onClick() }
            .padding(
                horizontal = RyggTheme.dimens.commonContentPadding8,
                vertical = RyggTheme.dimens.commonContentPadding4
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(RyggTheme.dimens.commonSpacing4)
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_sort),
            contentDescription = stringResource(R.string.library_sort),
            tint = RyggTheme.getColor(RyggColor.TextPrimary),
            modifier = Modifier.size(RyggTheme.dimens.iconSize24)
        )
        Text(
            text = if (isName) {
                stringResource(R.string.library_sort_name)
            } else {
                stringResource(R.string.library_sort_date)
            },
            style = RyggTheme.typography.labelLarge,
            color = RyggTheme.getColor(RyggColor.TextPrimary)
        )
    }
}

@Composable
private fun FavoritesFilterToggle(
    active: Boolean,
    onClick: () -> Unit
) {
    ToggleTarget(onClick = onClick) {
        Icon(
            imageVector = if (active) Icons.Default.Star else Icons.Outlined.StarBorder,
            contentDescription = stringResource(R.string.library_favorites_filter),
            tint = if (active) {
                RyggTheme.getColor(RyggColor.BrandGreen)
            } else {
                RyggTheme.getColor(RyggColor.TextSecondary)
            },
            modifier = Modifier.size(RyggTheme.dimens.iconSize24)
        )
    }
}

// 24dp glyph, 48dp touch target.
@Composable
private fun ToggleTarget(
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .size(RyggTheme.dimens.iconSize48)
            .clip(RyggShapes.chip)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}
