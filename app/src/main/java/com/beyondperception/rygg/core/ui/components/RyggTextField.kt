package com.beyondperception.rygg.core.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggShapes
import com.beyondperception.rygg.core.ui.theme.RyggTheme

@Composable
fun RyggTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    isPassword: Boolean = false,
    singleLine: Boolean = true,
    minLines: Int = 1,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    labelText: String? = null,
    labelTextColor: Color = RyggTheme.getColor(RyggColor.TextSecondary),
    placeholderText: String? = null,
    placeholderTextColor: Color = RyggTheme.getColor(RyggColor.TextSecondary),
    leadingIcon: Painter? = null,
    leadingIconTint: Color = RyggTheme.getColor(RyggColor.TextSecondary)
) {
    val isFocused = remember { mutableStateOf(false) }
    val isPasswordVisible = remember { mutableStateOf(false) }

    Column {
        labelText?.let {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(RyggTheme.dimens.commonContentPadding4),
                horizontalArrangement = Arrangement.Start
            ) {
                Text(
                    text = labelText,
                    color = labelTextColor,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        OutlinedTextField(
            value = value,
            onValueChange = {
                onValueChange(it)
            },
            enabled = isEnabled,
            visualTransformation = if (isPassword && !isPasswordVisible.value) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            singleLine = singleLine,
            minLines = minLines,
            maxLines = maxLines,
            placeholder = placeholderText?.let { text ->
                {
                    Text(
                        text = text,
                        color = placeholderTextColor
                    )
                }
            },
            leadingIcon = leadingIcon?.let { painter ->
                {
                    Icon(
                        painter = painter,
                        tint = leadingIconTint,
                        contentDescription = null,
                        modifier = Modifier.size(RyggTheme.dimens.iconSize24)
                    )
                }
            },
            trailingIcon = if (isPassword) {
                {
                    Icon(
                        painter = if (isPasswordVisible.value) {
                            painterResource(R.drawable.ic_eye)
                        } else {
                            painterResource(R.drawable.ic_eye_shut)
                        },
                        tint = RyggTheme.getColor(RyggColor.TextSecondary),
                        contentDescription = null,
                        modifier = Modifier
                            .size(RyggTheme.dimens.iconSize24)
                            .clickable {
                                isPasswordVisible.value = !isPasswordVisible.value
                            }
                    )
                }
            } else {
                null
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = RyggTheme.getColor(RyggColor.TextPrimary),
                unfocusedTextColor = RyggTheme.getColor(RyggColor.TextPrimary),
                focusedContainerColor = RyggTheme.getColor(RyggColor.SurfaceElevated),
                unfocusedContainerColor = RyggTheme.getColor(RyggColor.Surface),
                focusedPlaceholderColor = RyggTheme.getColor(RyggColor.TextSecondary),
                unfocusedPlaceholderColor = RyggTheme.getColor(RyggColor.TextSecondary),
                focusedBorderColor = RyggTheme.getColor(RyggColor.BrandGreen),
                unfocusedBorderColor = Color.Transparent
            ),
            shape = RyggShapes.medium,
            modifier = modifier.onFocusChanged {
                isFocused.value = it.isFocused
            }
        )
    }
}

@Preview
@Composable
fun RyggTextFieldPreview() {
    RyggTheme {
        RyggTextField(
            value = "Button text",
            onValueChange = {}
        )
    }
}
