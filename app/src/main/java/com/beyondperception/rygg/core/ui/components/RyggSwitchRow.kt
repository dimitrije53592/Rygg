package com.beyondperception.rygg.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggTheme

@Composable
fun RyggSwitchRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange
            )
            .padding(vertical = RyggTheme.dimens.commonContentPadding8),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(RyggTheme.dimens.commonSpacing12)
        ) {
            leadingIcon?.let { RyggIconBadge(icon = it) }
            Text(
                text = label,
                style = RyggTheme.typography.bodyLarge,
                color = RyggTheme.getColor(RyggColor.TextPrimary)
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = null,
            enabled = enabled,
            colors = SwitchDefaults.colors(
                checkedThumbColor = RyggTheme.getColor(RyggColor.OnBrand),
                checkedTrackColor = RyggTheme.getColor(RyggColor.BrandGreen),
                checkedBorderColor = RyggTheme.getColor(RyggColor.BrandGreen),
                uncheckedThumbColor = RyggTheme.getColor(RyggColor.SurfaceElevated),
                uncheckedTrackColor = RyggTheme.getColor(RyggColor.ControlOff),
                uncheckedBorderColor = RyggTheme.getColor(RyggColor.ControlOff)
            )
        )
    }
}
