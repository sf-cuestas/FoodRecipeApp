package com.example.foodrecipeapp.search.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.foodrecipeapp.R
import com.example.foodrecipeapp.app.components.Badge
import com.example.foodrecipeapp.home.data.FastSearch
import com.example.foodrecipeapp.ui.theme.Padding
import org.koin.androidx.compose.koinViewModel

@Composable
fun SearchPage(
    modifier: Modifier = Modifier,
    searchViewModel: SearchViewModel = koinViewModel(),
) {
    val uiState = searchViewModel.uiState.collectAsStateWithLifecycle()
    Column(modifier = modifier.fillMaxSize()) {
        SearchingBar {
            searchViewModel.searchRecipes(it)
        }
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Padding.l),
            horizontalArrangement = Arrangement.spacedBy(Padding.s)
        ) {
            items(FastSearch.entries) { entry ->
                Badge(
                    text = entry.text,
                    backgroundColor = Color.White
                )
            }
        }
        when (uiState.value.isLoading) {
            true -> Text("searching")
            false -> {
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .fillMaxWidth()
                        .padding(Padding.xl),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    uiState.value.recipesFounded?.forEach { recipe ->
                        SearchListItem(
                            title = recipe.recipe_name,
                            subtitle = recipe.recipe_description
                        )
                    }
                }
            }
        }

    }

}

@Composable
fun SearchingBar(searchText: (String) -> Unit) {
    var text by remember { mutableStateOf("") }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Padding.l),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp)),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                focusedLabelColor = Color.Transparent
            ),
            leadingIcon =
                {
                    Icon(
                        modifier = Modifier.padding(
                            start = Padding.l,
                            top = Padding.m,
                            end = Padding.m,
                            bottom = Padding.m
                        ),
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = null
                    )
                },
            placeholder = { Text("Search recipes, ingredients ...") },
            value = text,
            onValueChange = { newText ->
                text = newText
                searchText(text)
            })
    }
}

@Composable
fun SearchListItem(title: String? = null, subtitle: String? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .clip(RoundedCornerShape(8.dp)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.padding(Padding.l)) {
            title?.let { Text(it) }
            subtitle?.let { Text(it) }
        }
        Icon(
            painter = painterResource(R.drawable.arrow_forward),
            contentDescription = null
        )
    }
}