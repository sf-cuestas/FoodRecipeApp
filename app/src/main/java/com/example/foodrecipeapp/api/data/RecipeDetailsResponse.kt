package com.example.foodrecipeapp.api.data

import com.example.foodrecipeapp.app.data.Ingredient
import com.example.foodrecipeapp.app.data.RecipeType
import kotlinx.serialization.Serializable

@Serializable
data class RecipeDetailsResponse(val recipe: RecipeDetails)

@Serializable
data class RecipeDetails(
    val cooking_time_min: String?,
    val directions: Directions?,
    val grams_per_portion: String?,
    val ingredients: IngredientsRecipeDetails?,
    val number_of_servings: String?,
    val preparation_time_min: String?,
    val rating: String?,
    val recipe_categories: RecipeCategories?,
    val recipe_description: String?,
    val recipe_id: String?,
    val recipe_images: RecipeImage?,
    val recipe_name: String?,
    val recipe_types: RecipeType?,
    val recipe_url: String?,
    val serving_sizes: ServingSizes?

)

@Serializable
data class Directions(
    val direction: List<DirectionDetails>
)

@Serializable
data class DirectionDetails(val direction_description: String, val direction_number: String)

@Serializable
data class RecipeCategories(
    val recipe_category: List<RecipeCategory>
)

@Serializable
data class RecipeCategory(
    val recipe_category_name: String,
    val recipe_category_url: String
)

@Serializable
data class RecipeImage(val recipe_image: List<String>)

@Serializable
data class ServingSizes(val serving: Serving)

@Serializable
data class Serving(
    val calcium: String,
    val calories: String,
    val carbohydrate: String,
    val cholesterol: String,
    val fat: String,
    val fiber: String,
    val iron: String,
    val monounsaturated_fat: String,
    val polyunsaturated_fat: String,
    val potassium: String,
    val protein: String,
    val saturated_fat: String,
    val serving_size: String,
    val sodium: String,
    val sugar: String,
    val trans_fat: String,
    val vitamin_a: String,
    val vitamin_c: String
)

@Serializable
data class IngredientsRecipeDetails(val ingredient: List<Ingredient>)