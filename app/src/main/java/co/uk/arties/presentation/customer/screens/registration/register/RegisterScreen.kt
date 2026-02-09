package co.uk.arties.presentation.customer.screens.registration.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.presentation.customer.screens.registration.register.state.RegisterEvent
import co.uk.arties.presentation.customer.screens.registration.register.state.RegisterUiState
import co.uk.arties.presentation.shared.components.MainButton
import co.uk.arties.presentation.shared.components.MainTextField
import co.uk.arties.presentation.shared.components.SecondaryButton
import co.uk.arties.ui.theme.ArtiesTheme
import co.uk.arties.utils.clickable

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    uiState: RegisterUiState,
    onEvent: (RegisterEvent) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.home_screen_title),
            style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = stringResource(R.string.register_screen_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(32.dp))
        MainTextField(
            modifier = Modifier.fillMaxWidth(),
            title = R.string.register_screen_name,
            value = uiState.name,
            leadingIcon = R.drawable.ic_nav_profile,
            onValueChange = { onEvent(RegisterEvent.NameChanged(it)) },
            hint = R.string.register_screen_name_hint
        )
        Spacer(modifier = Modifier.height(16.dp))
        MainTextField(
            modifier = Modifier.fillMaxWidth(),
            title = R.string.register_screen_email,
            value = uiState.email,
            leadingIcon = R.drawable.ic_mail,
            keyboardType = KeyboardType.Email,
            onValueChange = { onEvent(RegisterEvent.EmailChanged(it)) },
            hint = R.string.register_screen_email_hint
        )
        Spacer(modifier = Modifier.height(16.dp))
        MainTextField(
            modifier = Modifier.fillMaxWidth(),
            value = uiState.password,
            title = R.string.register_screen_password,
            leadingIcon = R.drawable.ic_profile_password,
            onValueChange = { onEvent(RegisterEvent.PasswordChanged(it)) },
            hint = R.string.register_screen_password_hint,
            isPassword = true
        )
        Spacer(modifier = Modifier.height(32.dp))
        MainButton(
            modifier = Modifier.fillMaxWidth(),
            text = R.string.register_screen_register_button,
            onClick = { onEvent(RegisterEvent.RegisterClicked) }
        )
        Spacer(modifier = Modifier.height(8.dp))
        SecondaryButton(
            modifier = Modifier.fillMaxWidth(),
            text = R.string.register_screen_google_login_button,
            icon = R.drawable.ic_google_logo,
            onClick = { onEvent(RegisterEvent.GoogleLoginClicked) },
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row {
            Text(
                text = stringResource(R.string.register_screen_already_have_an_account),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.padding(horizontal = 2.dp))
            Text(
                modifier = Modifier.clickable { onEvent(RegisterEvent.AlreadyHaveAnAccountClicked) },
                text = stringResource(R.string.login_screen_login_now),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun RegisterScreenPreview() {
    ArtiesTheme {
        RegisterScreen(
            uiState = RegisterUiState(),
            onEvent = {}
        )
    }
}