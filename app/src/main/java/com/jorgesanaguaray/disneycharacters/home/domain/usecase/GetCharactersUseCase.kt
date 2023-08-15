package com.jorgesanaguaray.disneycharacters.home.domain.usecase

import com.jorgesanaguaray.disneycharacters.core.domain.Character
import com.jorgesanaguaray.disneycharacters.home.domain.HomeRepository

/**
 * Created by Jorge Sanaguaray
 */

class GetCharactersUseCase(

    private val homeRepository: HomeRepository

) {

    suspend operator fun invoke(): Result<List<Character>> {
        return homeRepository.getCharacters()
    }

}