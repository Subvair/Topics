package com.example.topics.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @StringRes val titleRes: Int,
    val count: Int,
    @DrawableRes val imageRes: Int
)
