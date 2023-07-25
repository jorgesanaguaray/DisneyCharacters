package com.jorgesanaguaray.disneycharacters.detail.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jorgesanaguaray.disneycharacters.core.presentation.component.CoreHeader
import com.jorgesanaguaray.disneycharacters.detail.presentation.component.DetailCharacter

/**
 * Created by Jorge Sanaguaray
 */

@Composable
fun DetailScreen(
    id: Int,
    detailViewModel: DetailViewModel,
    modifier: Modifier = Modifier
) {

    val detailState = detailViewModel.detailState

    if (detailState.isLoading) {

        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier.fillMaxSize()
        ) {
            CircularProgressIndicator()
        }

    } else {

        detailViewModel.getCharacterById(id)

        Column(modifier = modifier.fillMaxSize()) {

            CoreHeader(
                title = detailState.character.name,
                modifier = Modifier.padding(16.dp)
            )

            Divider()

            DetailCharacter(character = detailState.character)

        }

    }

}