package com.example.foodrecipeapp.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.foodrecipeapp.R
import com.example.foodrecipeapp.api.data.RecipeDetails
import com.example.foodrecipeapp.ui.theme.Padding
import com.example.foodrecipeapp.ui.theme.TextStyleTheme
import com.example.foodrecipeapp.app.components.ButtonIcon
import com.example.foodrecipeapp.app.components.ProfileLabel
import com.example.foodrecipeapp.ui.theme.FoodRecipeAppTheme

@Composable
fun BigFoodCard(recipeDetails: RecipeDetails, onClickButton: () -> Unit = {}) {
    Card(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .fillMaxWidth()
            .height(432.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .background(color = Color.White)
        ) {
            FoodCardBackground(
                modifier = Modifier.height(256.dp),
                recipeSubtitle = "RECIPE OF THE DAY!",
                recipeTitle = recipeDetails.recipe_name,
                preparationTime = 35,
                imageUrl = recipeDetails.recipe_images?.recipe_image?.first()
            )
            GeneralRecipeInfo(
                modifier = Modifier.padding(top = Padding.l, start = Padding.l, end = Padding.l),
                rating = recipeDetails.rating,
                difficultyLevel = recipeDetails.recipe_types?.recipe_type.toString(),
                calories = recipeDetails.serving_sizes?.serving?.calories
            )
            recipeDetails.recipe_description?.let {
                Text(
                    modifier = Modifier.padding(Padding.l),
                    text = recipeDetails.recipe_description,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyleTheme.paragraphTextStyle
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = Padding.l),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ProfileLabel("auto")
                ButtonIcon(
                    text = stringResource(R.string.home_recipe_card_start),
                    onClick = onClickButton,
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow),
                            contentDescription = null
                        )
                    })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BigFoodCardPreview() {
    FoodRecipeAppTheme {
        //BigFoodCard(Recipe())
    }
}