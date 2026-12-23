package com.example.monmontrealapp.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.monmontrealapp.R


/*
* Ensemble de catégories existantes dans l'application
* */
enum class Category(@StringRes val labelResId: Int, @DrawableRes val imageResId: Int, @DrawableRes val iconResId: Int) {
    CAFE(R.string.CAFE, R.drawable.categorie_cafe_1, R.drawable.icone_tasse_cafe),
    PARC(R.string.PARC, R.drawable.categorie_parc_1, R.drawable.icone_parc),
    MUSEE(R.string.MUSEE, R.drawable.categorie_musee, R.drawable.icone_musee),
    RESTAURANT(R.string.RESTAURANT, R.drawable.categorie_restaurant_1, R.drawable.icone_restaurant)
}

