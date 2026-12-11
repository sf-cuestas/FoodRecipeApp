package com.example.foodrecipeapp.search.domain

import com.example.foodrecipeapp.app.data.Recipe

data class SearchControllerState(
    val recipesFounded: List<Recipe>? = null,
    val isLoading: Boolean = false,
    val error: Boolean? = null
)