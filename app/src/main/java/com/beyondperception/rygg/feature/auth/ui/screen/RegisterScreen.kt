package com.beyondperception.rygg.feature.auth.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.ui.components.RyggPrimaryButton
import com.beyondperception.rygg.core.ui.components.RyggTextField
import com.beyondperception.rygg.core.ui.theme.RyggColor
import com.beyondperception.rygg.core.ui.theme.RyggTheme
import com.beyondperception.rygg.feature.auth.ui.components.AuthScaffold
import com.beyondperception.rygg.feature.auth.ui.viewmodel.RegisterUiState

@Composable
fun RegisterScreen(params: RegisterScreenParams) {
    AuthScaffold(
        showSkip = true,
        onSkipClick = params.onSkipClick
    ) {
        Text(
            text = stringResource(R.string.register_title),
            style = RyggTheme.typography.headlineMedium,
            color = RyggTheme.getColor(RyggColor.TextPrimary),
            modifier = Modifier.padding(bottom = RyggTheme.dimens.commonContentPadding8)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(RyggTheme.dimens.commonSpacing16)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                RyggTextField(
                    value = params.uiState.name,
                    onValueChange = params.onNameChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    labelText = stringResource(R.string.auth_name),
                    leadingIcon = painterResource(R.drawable.ic_name)
                )
            }
            Box(modifier = Modifier.weight(1f)) {
                RyggTextField(
                    value = params.uiState.surname,
                    onValueChange = params.onSurnameChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    labelText = stringResource(R.string.auth_surname),
                    leadingIcon = painterResource(R.drawable.ic_name)
                )
            }
        }
        RyggTextField(
            value = params.uiState.email,
            onValueChange = params.onEmailChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            labelText = stringResource(R.string.auth_email),
            leadingIcon = painterResource(R.drawable.ic_email)
        )
        RyggTextField(
            value = params.uiState.password,
            onValueChange = params.onPasswordChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isPassword = true,
            labelText = stringResource(R.string.auth_password),
            leadingIcon = painterResource(R.drawable.ic_password)
        )
        RyggTextField(
            value = params.uiState.confirmPassword,
            onValueChange = params.onConfirmPasswordChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isPassword = true,
            labelText = stringResource(R.string.auth_confirm_password),
            leadingIcon = painterResource(R.drawable.ic_password)
        )

        if (params.uiState.passwordMismatch) {
            Text(
                text = stringResource(R.string.auth_password_mismatch),
                style = RyggTheme.typography.bodyMedium,
                color = RyggTheme.getColor(RyggColor.Error)
            )
        }

        params.uiState.errorMessage?.let { message ->
            Text(
                text = message,
                style = RyggTheme.typography.bodyMedium,
                color = RyggTheme.getColor(RyggColor.Error),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        RyggPrimaryButton(
            text = stringResource(R.string.register_button),
            onClick = params.onRegisterClick,
            modifier = Modifier.fillMaxWidth(),
            isLoading = params.uiState.isLoading
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.register_have_account),
                color = RyggTheme.getColor(RyggColor.TextSecondary)
            )
            Spacer(Modifier.size(RyggTheme.dimens.commonSpacing4))
            Text(
                text = stringResource(R.string.login_button),
                color = RyggTheme.getColor(RyggColor.BrandGreen),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    params.onBackClick()
                }
            )
        }
    }
}

data class RegisterScreenParams(
    val uiState: RegisterUiState,
    val onSkipClick: () -> Unit,
    val onNameChange: (String) -> Unit,
    val onSurnameChange: (String) -> Unit,
    val onEmailChange: (String) -> Unit,
    val onPasswordChange: (String) -> Unit,
    val onConfirmPasswordChange: (String) -> Unit,
    val onRegisterClick: () -> Unit,
    val onBackClick: () -> Unit
)
