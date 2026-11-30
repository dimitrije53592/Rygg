package com.beyondperception.rygg.core.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object Dimensions {
    val zeroPadding: Dp = 0.dp

    val commonContentPadding4: Dp = 4.dp
    val commonContentPadding8: Dp = 8.dp
    val commonContentPadding12: Dp = 12.dp
    val commonContentPadding16: Dp = 16.dp
    val commonContentPadding20: Dp = 20.dp
    val commonContentPadding24: Dp = 24.dp
    val commonContentPadding32: Dp = 32.dp
    val commonContentPadding40: Dp = 40.dp
    val commonContentPadding48: Dp = 48.dp
    val commonContentPadding56: Dp = 56.dp
    val commonContentPadding64: Dp = 64.dp
    val commonContentPadding80: Dp = 80.dp

    val followRouteToolbarPadding: Dp = 240.dp

    val detailsHeroHeight: Dp = 260.dp
    val folderRouteListMaxHeight: Dp = 360.dp
    val elevationProfileHeight: Dp = 120.dp
    val detailsSkeletonStats: Dp = 168.dp
    val calloutMaxWidth: Dp = 280.dp
    val calloutDescriptionMaxHeight: Dp = 120.dp
    val calloutTailSize: Dp = 12.dp

    val commonSpacing2: Dp = 2.dp
    val commonSpacing4: Dp = 4.dp
    val commonSpacing8: Dp = 8.dp
    val commonSpacing12: Dp = 12.dp
    val commonSpacing16: Dp = 16.dp
    val commonSpacing20: Dp = 20.dp
    val commonSpacing24: Dp = 24.dp
    val commonSpacing32: Dp = 32.dp
    val commonSpacing40: Dp = 40.dp
    val commonSpacing48: Dp = 48.dp
    val commonSpacing64: Dp = 64.dp

    val iconSize16: Dp = 16.dp
    val iconSize18: Dp = 18.dp
    val iconSize24: Dp = 24.dp
    val iconSize32: Dp = 32.dp
    val iconSize40: Dp = 40.dp
    val iconSize48: Dp = 48.dp
    val iconSize64: Dp = 64.dp
    val iconSize80: Dp = 80.dp
    val iconSize92: Dp = 92.dp
    val iconSize100: Dp = 100.dp
    val emptyStateArt: Dp = 120.dp

    val recordButtonSize: Dp = 132.dp
    val recordSecondaryButtonSize: Dp = 72.dp
    val holdButtonSize: Dp = 96.dp
    val holdRingStroke: Dp = 4.dp
    val holdRingGap: Dp = 4.dp
    val gpsRingStroke: Dp = 3.dp
    val gpsRingGap: Dp = 8.dp

    val segmentedHeight: Dp = 48.dp
    val segmentedHeightTall: Dp = 76.dp

    val thumbnailSize66: Dp = 66.dp
    val avatarSize: Dp = 64.dp
    val listRowHeight: Dp = 56.dp
    val badgeSize24: Dp = 24.dp
    val bulletSize6: Dp = 6.dp
    val chartMarker5: Dp = 5.dp
    val statusDotSize8: Dp = 8.dp
    val statusDotSize10: Dp = 10.dp

    val radius0: Dp = 0.dp
    val radius4: Dp = 4.dp
    val radius8: Dp = 8.dp
    val radius12: Dp = 12.dp
    val radius16: Dp = 16.dp
    val radius20: Dp = 20.dp
    val radius24: Dp = 24.dp
    val radius28: Dp = 28.dp

    val border0: Dp = 0.dp
    val border1: Dp = 1.dp
    val border2: Dp = 2.dp
    val border3: Dp = 3.dp

    val elevation0: Dp = 0.dp
    val elevation2: Dp = 2.dp
    val elevation4: Dp = 4.dp
    val elevation8: Dp = 8.dp
    val elevation16: Dp = 16.dp
    val elevation24: Dp = 24.dp

    val buttonSize32: Dp = 32.dp
    val buttonSize40: Dp = 40.dp
    val buttonSize50: Dp = 50.dp

    val progressIndicator20: Dp = 20.dp

    val actionSize44: Dp = 44.dp

    val bottomBarHeight64: Dp = 64.dp

    // Badge (32) + gap (12): dividers line up with row text.
    val listDividerInset: Dp = 44.dp
    val navIndicatorWidth: Dp = 56.dp
    val navIndicatorHeight: Dp = 32.dp

    val fabSize72: Dp = 72.dp
    val fabRaise24: Dp = 24.dp
    val fabLift8: Dp = 8.dp
}

val LocalRyggDimensions = staticCompositionLocalOf { Dimensions }
