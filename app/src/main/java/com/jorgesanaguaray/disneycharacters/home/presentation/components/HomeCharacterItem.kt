package com.jorgesanaguaray.disneycharacters.home.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jorgesanaguaray.disneycharacters.core.domain.Character

/**
 * Created by Jorge Sanaguaray
 */

@Composable
fun HomeCharacterItem(
    character: Character,
    modifier: Modifier = Modifier
) {

    Column(modifier = modifier) {
        Text(text = character.name, modifier = Modifier.padding(12.dp))
        Divider()
    }

}