package com.jorgesanaguaray.disneycharacters.home.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.jorgesanaguaray.disneycharacters.R
import com.jorgesanaguaray.disneycharacters.home.presentation.components.HomeCharacterColumn
import com.jorgesanaguaray.disneycharacters.home.presentation.components.HomeHeader

/**
 * Created by Jorge Sanaguaray
 */

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel,
    modifier: Modifier = Modifier,
    onClick: (Int) -> Unit
) {

    val homeState = homeViewModel.homeState

    if (homeState.isLoading) {

        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier.fillMaxSize()
        ) {
            CircularProgressIndicator()
        }

    }

    if (homeState.characters.isNotEmpty()) {

        Column(modifier = modifier.fillMaxSize()) {

            HomeHeader(
                title = stringResource(id = R.string.app_name),
                modifier = Modifier.padding(16.dp)
            )

            Divider()

            HomeCharacterColumn(
                homeViewModel = homeViewModel
            ) {
                onClick(it)
            }

        }

    }

}