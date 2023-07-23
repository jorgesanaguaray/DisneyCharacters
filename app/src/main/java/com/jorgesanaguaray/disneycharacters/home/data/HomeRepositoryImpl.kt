package com.jorgesanaguaray.disneycharacters.home.data

import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterDao
import com.jorgesanaguaray.disneycharacters.core.data.mapper.toDatabase
import com.jorgesanaguaray.disneycharacters.core.data.mapper.toDomain
import com.jorgesanaguaray.disneycharacters.core.data.remote.CharacterApi
import com.jorgesanaguaray.disneycharacters.core.domain.Character
import com.jorgesanaguaray.disneycharacters.home.domain.HomeRepository

/**
 * Created by Jorge Sanaguaray
 */

class HomeRepositoryImpl(

    private val characterApi: CharacterApi,
    private val characterDao: CharacterDao

) : HomeRepository {

    override suspend fun getCharacters(): List<Character> {

        var charactersEntity = characterDao.getCharacters()

        if (charactersEntity.isEmpty()) {

            getRemoteCharacters()
            charactersEntity = characterDao.getCharacters()

        }

        return charactersEntity.map {
            it.toDomain()
        }

    }

    private suspend fun getRemoteCharacters() {

        try {

            val charactersDto = characterApi.getCharacters()

            charactersDto.data.map {
                characterDao.insertCharacter(it.toDatabase())
            }

        }catch (e: Exception) {
            emptyList()
        }

    }

}