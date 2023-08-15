package com.jorgesanaguaray.disneycharacters.detail.domain

import com.jorgesanaguaray.disneycharacters.core.domain.Character

/**
 * Created by Jorge Sanaguaray
 */

interface DetailRepository {

    suspend fun getCharacterById(id: Int): Result<Character>

}