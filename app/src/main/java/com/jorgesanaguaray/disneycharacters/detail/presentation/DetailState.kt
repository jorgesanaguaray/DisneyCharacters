package com.jorgesanaguaray.disneycharacters.detail.presentation

import com.jorgesanaguaray.disneycharacters.core.domain.Character

/**
 * Created by Jorge Sanaguaray
 */

data class DetailState(

    val character: Character = Character(0, "", ""),
    val isLoading: Boolean = false

)