package co.uk.arties.presentation.shared.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import co.uk.arties.presentation.shared.models.RadioItem
import co.uk.arties.ui.theme.ArtiesTheme
import co.uk.arties.utils.clickable
import co.uk.arties.utils.toColor

@Composable
fun RadioButtonGroup(
    modifier: Modifier = Modifier,
    title: String,
    description: String? = null,
    items: List<RadioItem> = emptyList()
) {
    var selectedOption by remember { mutableIntStateOf(1) }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.5.dp)
                .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
        )
        Text(
            modifier = Modifier.padding(horizontal = 16.dp).padding(top = 16.dp, bottom = 8.dp),
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(items) { item ->
                RadioButton(
                    text = item.text,
                    selected = selectedOption == item.id,
                    onClick = { selectedOption = item.id }
                )
            }
        }
        Spacer(modifier = Modifier.padding(vertical = 8.dp))
        description?.let {
            Text(
                modifier = Modifier.padding(horizontal = 16.dp),
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.padding(vertical = 8.dp))
        }
        Spacer(modifier = Modifier.padding(vertical = 8.dp))
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(0.5.dp)
                .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
        )
    }
}

@Composable
fun RadioButton(
    modifier: Modifier = Modifier,
    text: Pair<String, String>? = null,
    selected: Boolean = false,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .height(40.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                shape = RoundedCornerShape(50.dp)
            )
            .border(
                width = 1.dp,
                color = if (selected)
                    MaterialTheme.colorScheme.primary
                else
                    Color.Transparent,
                shape = RoundedCornerShape(50.dp)
            )
            .clip(RoundedCornerShape(50.dp))
            .clickable { onClick() }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .aspectRatio(1f)
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(100.dp)
                )
        ) {
            text?.let {
                if (text.first.startsWith('#')) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                color = text.first.toColor(),
                                shape = RoundedCornerShape(50.dp)
                            )
                    )
                } else {
                    Text(
                        modifier = Modifier.align(Alignment.Center),
                        text = it.first,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
        Spacer(modifier = Modifier.padding(horizontal = 4.dp))
        Text(
            text = text?.second ?: "",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )


    }
}

@PreviewLightDark
@Composable
private fun RadioButtonGroupPreview() {
    ArtiesTheme {
        RadioButtonGroup(
            title = "Size",
            items = listOf(
                RadioItem(
                    id = 1,
                    text = "S" to "Small",
                    isSelected = true
                ),
                RadioItem(
                    id = 2,
                    text = "M" to "Medium",
                    isSelected = false
                ),
                RadioItem(
                    id = 3,
                    text = "L" to "Large",
                    isSelected = false
                )
            )
        )
    }
}

@PreviewLightDark
@Composable
private fun RadioButtonPreview() {
    ArtiesTheme {
        RadioButton(
            text = "S" to "Small",
            selected = true
        )
    }
}