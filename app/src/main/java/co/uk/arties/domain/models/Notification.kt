package co.uk.arties.domain.models

import androidx.annotation.DrawableRes

data class Notification(
    val id: Int,
    val title: String,
    val description: String,
    val date: String,
    @DrawableRes val image: Int
)