package co.uk.arties.presentation.shared.models

data class RadioItem(
    val id: Int,
    val text: Pair<String, String>, //"S" to "Small" or "#FF5722" to "Orange"
    val isSelected: Boolean
)
