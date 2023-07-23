package com.jorgesanaguaray.disneycharacters.home.presentation

import com.jorgesanaguaray.disneycharacters.core.domain.Character

/**
 * Created by Jorge Sanaguaray
 */

data class HomeState(

    val characters: List<Character> = emptyList(),
    val isLoading: Boolean = false

)