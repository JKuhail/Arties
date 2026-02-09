package co.uk.arties.presentation.shared.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.ui.theme.ArtiesTheme

@Composable
fun MainTextField(
    modifier: Modifier = Modifier,
    @StringRes title: Int? = null,
    value: String,
    onValueChange: (String) -> Unit = {},
    @StringRes hint: Int? = null,
    @DrawableRes leadingIcon: Int? = null,
    isPassword: Boolean = false,
    maxChars: Int = Int.MAX_VALUE,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column {
        Text(
            text = title?.let { stringResource(id = it) } ?: "",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(5.dp))
        OutlinedTextField(
            modifier = modifier,
            value = value.take(maxChars), //Enforce max characters
            onValueChange = { if (it.length <= maxChars) onValueChange(it) },
            maxLines = 1,
            placeholder = {
                hint?.let {
                    Text(text = stringResource(hint),)
                }
            },
            leadingIcon = {
                leadingIcon?.let {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        painter = painterResource(id = leadingIcon),
                        contentDescription = null
                    )
                }
            },
            trailingIcon = {
                if (isPassword) {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            painter = if (passwordVisible) painterResource(R.drawable.ic_visibility) else painterResource(
                                R.drawable.ic_visibility_off
                            ),
                            contentDescription = if (passwordVisible) "Hide password" else "Show password"
                        )
                    }
                }
            },
            visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = keyboardType,
                imeAction = imeAction
            ),
            keyboardActions = keyboardActions,
            shape = MaterialTheme.shapes.small
        )
    }
}


@PreviewLightDark
@Composable
private fun MainTextFieldPreview() {
    ArtiesTheme {
        MainTextField(
            title = R.string.mobile_title,
            value = "",
            hint = R.string.mobile_hint,
            leadingIcon = R.drawable.ic_phone,
            isPassword = true
        )
    }
}
