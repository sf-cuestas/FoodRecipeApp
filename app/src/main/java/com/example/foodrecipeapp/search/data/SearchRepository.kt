package com.example.foodrecipeapp.search.data

import com.example.foodrecipeapp.api.ApiFood
import com.example.foodrecipeapp.api.data.RecipeApiResponse

class SearchRepository(val foodNetworkConnection: ApiFood) {
    suspend fun searchRecipe(
        authorization: String,
        wordToSearch: String
    ): Result<RecipeApiResponse> {
        return try {
            val result =
                foodNetworkConnection.getRecipes("Bearer $authorization", null,wordToSearch)
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}