package com.beyondperception.rygg.feature.map.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.components.RyggDialog
import com.beyondperception.rygg.core.ui.components.RyggPrimaryButton
import com.beyondperception.rygg.core.ui.components.RyggSecondaryButton
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggShapes
import com.beyondperception.rygg.core.ui.theme.RyggTheme

@Composable
internal fun OfflineCoverageDialog(
    isOnline: Boolean,
    onDownload: (dontShowAgain: Boolean) -> Unit,
    onFollowAnyway: (dontShowAgain: Boolean) -> Unit,
    onCancel: (dontShowAgain: Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    var dontShowAgain by remember { mutableStateOf(false) }

    RyggDialog(
        title = stringResource(R.string.map_coverage_title),
        onDismissRequest = onDismiss,
        icon = Icons.Outlined.CloudOff,
        iconTint = RyggTheme.getColor(RyggColor.Warning),
        iconBackgroundColor = RyggTheme.getColor(RyggColor.Warning).copy(alpha = WARNING_BADGE_ALPHA),
        message = stringResource(if (isOnline) R.string.map_coverage_message else R.string.map_coverage_message_offline)
    ) {
        DontShowAgainRow(
            checked = dontShowAgain,
            onCheckedChange = { dontShowAgain = it }
        )
        if (isOnline) {
            RyggPrimaryButton(
                text = stringResource(R.string.map_coverage_download),
                onClick = { onDownload(dontShowAgain) },
                modifier = Modifier.fillMaxWidth()
            )
            RyggSecondaryButton(
                text = stringResource(R.string.map_coverage_follow_anyway),
                onClick = { onFollowAnyway(dontShowAgain) },
                textColor = RyggTheme.getColor(RyggColor.TextSecondary),
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            RyggPrimaryButton(
                text = stringResource(R.string.map_coverage_follow_anyway),
                onClick = { onFollowAnyway(dontShowAgain) },
                modifier = Modifier.fillMaxWidth()
            )
            RyggSecondaryButton(
                text = stringResource(R.string.offline_cancel),
                onClick = { onCancel(dontShowAgain) },
                textColor = RyggTheme.getColor(RyggColor.TextSecondary),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DontShowAgainRow(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RyggShapes.chip)
            .toggleable(value = checked, role = Role.Checkbox, onValueChange = onCheckedChange)
            .padding(vertical = RyggTheme.dimens.commonContentPadding4),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(RyggTheme.dimens.commonSpacing8)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = null,
            colors = CheckboxDefaults.colors(
                checkedColor = RyggTheme.getColor(RyggColor.BrandGreen),
                uncheckedColor = RyggTheme.getColor(RyggColor.Outline),
                checkmarkColor = RyggTheme.getColor(RyggColor.OnBrand)
            )
        )
        Text(
            text = stringResource(R.string.map_coverage_dont_show_again),
            style = RyggTheme.typography.bodyMedium,
            color = RyggTheme.getColor(RyggColor.TextPrimary)
        )
    }
}

private const val WARNING_BADGE_ALPHA = 0.12f

@Preview
@Composable
private fun OfflineCoverageDialogPreview() {
    RyggTheme {
        OfflineCoverageDialog(isOnline = true, onDownload = {}, onFollowAnyway = {}, onCancel = {}, onDismiss = {})
    }
}
