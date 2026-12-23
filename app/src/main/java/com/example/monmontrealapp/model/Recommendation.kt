package com.example.monmontrealapp.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


/*
* Data Class contenant les données pour chaque instance du type Recommendation.
* petFriendly, et les coordonnées du lieu seront utilisées pour le projet finale avec un API de Google Maps
* */
data class Recommendation(
    @StringRes val nameResId: Int,
    @DrawableRes val imageResId: Int,
    val category: Category,
    val description: String,
    val petFriendly: Boolean,
    val positionLat: Double,
    val positionLon: Double,
    val note: Double = 4.7          // TODO: Pour le projet, modifier la liste de Recommendations avec des vraies notes
)
