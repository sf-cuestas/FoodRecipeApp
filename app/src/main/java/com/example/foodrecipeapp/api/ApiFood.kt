package com.example.foodrecipeapp.api

import com.example.foodrecipeapp.api.data.RecipeApiResponse
import com.example.foodrecipeapp.api.data.RecipeDetailsResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface ApiFood {
    @GET("recipes/search/v3")
    suspend fun getRecipes(
        @Header("Authorization") authorization: String,
        @Query("region") region: String?,
        @Query("search_expression") stringToSearch: String?,
    ): RecipeApiResponse

    @GET("recipe/v2")
    suspend fun getRecipeDetail(
        @Header("Authorization") authorization: String,
        @Query("recipe_id") recipeId: String
    ): RecipeDetailsResponse
}