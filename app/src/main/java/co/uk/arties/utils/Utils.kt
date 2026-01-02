package co.uk.arties.utils

import androidx.compose.ui.graphics.Color

fun String.toColor(): Color {
    val hex = replace("#", "")
    val colorLong = when (hex.length) {
        6 -> ("FF$hex").toLong(16) // add alpha if missing
        8 -> hex.toLong(16)
        else -> throw IllegalArgumentException("Invalid hex color")
    }
    return Color(colorLong)
}