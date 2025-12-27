package co.uk.arties.presentation.shared.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.R
import co.uk.arties.ui.theme.ArtiesTheme
import co.uk.arties.utils.rememberDebouncedClick

@Composable
fun MainButton(
    modifier: Modifier = Modifier,
    @StringRes text: Int,
    @DrawableRes icon: Int? = null,
    onClick: () -> Unit = { },
) {
    val debouncedClick = rememberDebouncedClick(onClick = onClick)

    Button(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        onClick = debouncedClick,
    ) {
        icon?.let {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
            )
            Spacer(modifier = Modifier.padding(horizontal = 4.dp))
        }
        Text(
            style = MaterialTheme.typography.titleSmall,
            text = stringResource(text)
        )
    }
}

@Composable
fun SecondaryButton(
    @StringRes text: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = { },
) {
    val debouncedClick = rememberDebouncedClick(onClick = onClick)

    OutlinedButton(
        modifier = modifier,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline
        ),
        colors = ButtonDefaults.outlinedButtonColors(

        ),
        shape = MaterialTheme.shapes.medium,
        onClick = debouncedClick
    ) {
        Text(
            style = MaterialTheme.typography.titleSmall,
            text = stringResource(text)
        )
    }
}

@Composable
fun TextButton(
    @StringRes text: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = { },
) {
    val debouncedClick = rememberDebouncedClick(onClick = onClick)

    Button(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        onClick = debouncedClick,
        colors = ButtonDefaults.buttonColors().copy(
            containerColor = Color.Transparent
        )
    ) {
        Text(
            style = MaterialTheme.typography.titleSmall,
            text = stringResource(text)
        )
    }
}

@Composable
fun MainIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
    ),
    content: @Composable () -> Unit
) {
    val debouncedClick = rememberDebouncedClick(onClick = onClick)

    FilledIconButton(
        modifier = modifier,
        onClick = debouncedClick,
        shape = shape,
        colors = colors,
        content = content
    )
}

@PreviewLightDark
@Composable
private fun MainButtonPreview() {
    ArtiesTheme {
        MainButton(
            text = R.string.sign_up
        )
    }
}

@PreviewLightDark
@Composable
private fun SecondaryButtonPreview() {
    ArtiesTheme {
        SecondaryButton(
            R.string.sign_up
        )
    }
}

@PreviewLightDark
@Composable
private fun TextButtonPreview() {
    ArtiesTheme {
        TextButton(
            R.string.sign_up
        )
    }
}