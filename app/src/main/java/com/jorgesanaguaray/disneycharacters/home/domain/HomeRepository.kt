package com.jorgesanaguaray.disneycharacters.home.domain

import com.jorgesanaguaray.disneycharacters.core.domain.Character

/**
 * Created by Jorge Sanaguaray
 */

interface HomeRepository {

    suspend fun getCharacters(): Result<List<Character>>

}