package com.example.foodrecipeapp.search.domain

import com.example.foodrecipeapp.authentication.data.AuthenticationRepository
import com.example.foodrecipeapp.search.data.SearchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SearchController(
    val searchRepository: SearchRepository,
    val authenticationRepository: AuthenticationRepository
) {
    private val _searchControllerState = MutableStateFlow(SearchControllerState())
    val searchControllerState = _searchControllerState.asStateFlow()

    suspend fun searchRecipe(wordToSearch: String): Result<Unit> =
        getAccessToken().onSuccess { token ->
            _searchControllerState.update { state ->
                state.copy(isLoading = true)
            }

            val result =
                searchRepository.searchRecipe(authorization = token, wordToSearch = wordToSearch)
            _searchControllerState.update { state ->
                result.fold(
                    onSuccess = { data ->
                        state.copy(recipesFounded = data.recipes.recipe, isLoading = false)
                    },
                    onFailure = {
                        state.copy(isLoading = false, error = true)
                    }
                )
            }
        }.map {}


    suspend fun getAccessToken(): Result<String> {
        val token = authenticationRepository.getToken()
        if (token.isValid()) {
            return Result.success(token.accessToken)
        }
        return authenticationRepository.fetchAccessToken().fold(
            onSuccess = { response -> Result.success(response.access_token) },
            onFailure = { Result.success("") }
        )
    }
}