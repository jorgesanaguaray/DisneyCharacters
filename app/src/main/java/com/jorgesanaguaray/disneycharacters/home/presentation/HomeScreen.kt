package com.jorgesanaguaray.disneycharacters.home.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.jorgesanaguaray.disneycharacters.home.presentation.components.HomeCharacterItem

/**
 * Created by Jorge Sanaguaray
 */

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel,
    modifier: Modifier = Modifier
) {

    val homeState = homeViewModel.homeState

    if (homeState.isLoading) {

        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }

    }

    if (homeState.characters.isNotEmpty()) {

        LazyColumn(modifier = modifier.fillMaxWidth()) {

            items(homeState.characters) {

                HomeCharacterItem(character = it, modifier = modifier)

            }

        }

    }

}