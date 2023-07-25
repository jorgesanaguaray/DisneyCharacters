package com.jorgesanaguaray.disneycharacters.detail.data

import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterDao
import com.jorgesanaguaray.disneycharacters.core.data.mapper.toDomain
import com.jorgesanaguaray.disneycharacters.core.domain.Character
import com.jorgesanaguaray.disneycharacters.detail.domain.DetailRepository

/**
 * Created by Jorge Sanaguaray
 */

class DetailRepositoryImpl(

    private val characterDao: CharacterDao

) : DetailRepository {

    override suspend fun getCharacterById(id: Int): Character {
        return characterDao.getCharacterById(id).toDomain()
    }

}