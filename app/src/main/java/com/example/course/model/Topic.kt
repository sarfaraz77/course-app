package com.example.course.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


data class Topic(
    @StringRes val courseNameId: Int,
    val associatedCoursesId: Int,
    @DrawableRes val imageResourceId: Int,
)
