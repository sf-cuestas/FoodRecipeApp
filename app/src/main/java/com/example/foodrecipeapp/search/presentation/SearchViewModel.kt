package com.example.foodrecipeapp.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipeapp.search.domain.SearchController
import kotlinx.coroutines.launch

class SearchViewModel(val searchController: SearchController) : ViewModel() {

    val uiState = searchController.searchControllerState

    fun searchRecipes(wordToSearch: String) {
        viewModelScope.launch {
            searchController.searchRecipe(wordToSearch)
        }
    }
}