package com.example.foodrecipeapp.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipeapp.api.data.RecipeDetails
import com.example.foodrecipeapp.app.data.Recipe
import com.example.foodrecipeapp.home.domain.HomeController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val recipes: List<Recipe>? = null,
    val recipeDetails: RecipeDetails? = null,
    val trendingRecipes: List<Recipe>? = null,
    val isLoading: Boolean = false,
    val error: Boolean? = null
)

class HomeViewModel(val homeController: HomeController) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        updateHomeInformation()
    }

    fun getRecipes() {
        viewModelScope.launch {
            homeController.getRecipes().onSuccess {
                _uiState.update { state ->
                    state.copy(recipes = homeController.homeControllerState.value.recipes)
                }
            }
        }
    }

    fun getRecipeDetails(recipeId: String) {
        viewModelScope.launch {
            homeController.getRecipeDetails(recipeId).onSuccess {
                _uiState.update { state ->
                    state.copy(recipeDetails = homeController.homeControllerState.value.recipeDetails)
                }
            }
        }
    }

    fun updateHomeInformation() {
        viewModelScope.launch {
            homeController.getRecipes().onSuccess {
                _uiState.update { state ->
                    state.copy(
                        recipes = homeController.homeControllerState.value.recipes,
                        trendingRecipes = homeController.homeControllerState.value.trendingRecipes
                    )
                }
                uiState.value.recipes?.let { recipes ->
                    if (recipes.isNotEmpty()) {
                        getRecipeDetails(recipes.first().recipe_id ?: "")
                    }

                }
            }
        }
    }
}