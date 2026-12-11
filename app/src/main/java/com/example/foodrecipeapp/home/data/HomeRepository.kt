package com.example.foodrecipeapp.home.data

import com.example.foodrecipeapp.api.ApiFood
import com.example.foodrecipeapp.api.data.RecipeApiResponse
import com.example.foodrecipeapp.api.data.RecipeDetailsResponse

class HomeRepository(val foodNetworkConnection: ApiFood) {
    suspend fun getRecipes(
        authorization: String,
        region: String? = null
    ): Result<RecipeApiResponse> {
        return try {
            val result = foodNetworkConnection.getRecipes("Bearer $authorization", region ?: "US")
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getRecipeDetails(
        authorization: String,
        recipeId: String
    ): Result<RecipeDetailsResponse> {
        return try {
            val result = foodNetworkConnection.getRecipeDetail(
                authorization = "Bearer $authorization",
                recipeId = recipeId
            )
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}