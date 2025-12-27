package co.uk.arties.utils

import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed

/**
 * Prevent multiple clicks for the same action - used for surfaces
 * @param debounceTime in ms
 */
fun Modifier.clickable(
    debounceTime: Long = 1000L,
    onClick: () -> Unit
): Modifier = composed {
    var lastClickTime by remember { mutableLongStateOf(0L) }

    clickable {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastClickTime > debounceTime) {
            lastClickTime = currentTime
            onClick()
        }
    }
}

/**
 * Prevent multiple clicks for the same action - used for buttons and icons
 * @param debounceTime in ms
 */
@Composable
fun rememberDebouncedClick(
    debounceTime: Long = 1000L,
    onClick: () -> Unit
): () -> Unit {
    var lastClickTime by remember { mutableLongStateOf(0L) }

    return {
        val now = System.currentTimeMillis()
        if (now - lastClickTime > debounceTime) {
            lastClickTime = now
            onClick()
        }
    }
}