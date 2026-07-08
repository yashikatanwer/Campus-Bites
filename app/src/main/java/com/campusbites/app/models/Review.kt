package com.campusbites.app.models

data class Review(

    val foodName: String = "",
    val rating: Float = 0f,
    val review: String = "",

    val fresh: Boolean = false,
    val hygienic: Boolean = false,
    val worthPrice: Boolean = false,

    val tooOily: Boolean = false,
    val tooSpicy: Boolean = false,
    val coldFood: Boolean = false,
    val staleFood: Boolean = false,
    val hygieneIssue: Boolean = false
)