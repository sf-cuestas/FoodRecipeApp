package com.example.foodrecipeapp.app.data

import kotlinx.serialization.Serializable

@Serializable
data class Ingredient(
    val food_id: String?,
    val food_name: String?,
    val ingredient_description: String?,
    val ingredient_url: String?,
    val measurement_description: String?,
    val number_of_units: String?,
    val serving_id: String?
)
