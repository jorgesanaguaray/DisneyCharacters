package com.jorgesanaguaray.disneycharacters.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.jorgesanaguaray.disneycharacters.core.domain.Character
import com.jorgesanaguaray.disneycharacters.home.presentation.HomeViewModel

/**
 * Created by Jorge Sanaguaray
 */

@Composable
fun HomeCharacterColumn(
    homeViewModel: HomeViewModel,
    modifier: Modifier = Modifier,
    onClick: (Int) -> Unit
) {

    val homeState = homeViewModel.homeState

    LazyColumn(modifier = modifier) {

        itemsIndexed(homeState.characters) { index, character ->

            if (index % 2 == 0) {

                Box(
                    modifier = Modifier.background(Color.LightGray.copy(alpha = 0.3f))
                ) {

                    HomeCharacterItem(character = character) {
                        onClick(it)
                    }

                }

            } else {

                Box(
                    modifier = Modifier
                ) {

                    HomeCharacterItem(character = character) {
                        onClick(it)
                    }

                }

            }

        }

    }

}

@Composable
private fun HomeCharacterItem(
    character: Character,
    modifier: Modifier = Modifier,
    onClick: (Int) -> Unit
) {

    Box(
        modifier = modifier.clickable { onClick(character.id) }
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {

            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(55.dp)
            )

            Text(
                text = character.name,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(8.dp)
            )

        }

    }

}