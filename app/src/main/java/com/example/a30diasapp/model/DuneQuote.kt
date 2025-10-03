package com.example.a30diasapp.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.a30diasapp.R

data class DuneQuote(
    @StringRes val dayRes: Int,
    @StringRes val titleRes: Int,
    @DrawableRes val imageRes: Int,
    @StringRes val descriptionRes: Int
)

object DuneQuotesRepository {
    val quotes = listOf(
        DuneQuote(
            dayRes = R.string.day_1,
            titleRes = R.string.title_1,
            imageRes = R.drawable.dune_image_1,
            descriptionRes = R.string.description_1
        ),
        DuneQuote(
            dayRes = R.string.day_2,
            titleRes = R.string.title_2,
            imageRes = R.drawable.dune_image_2,
            descriptionRes = R.string.description_2
        ),
        DuneQuote(
            dayRes = R.string.day_3,
            titleRes = R.string.title_3,
            imageRes = R.drawable.dune_image_3,
            descriptionRes = R.string.description_3
        ),
    )
}
