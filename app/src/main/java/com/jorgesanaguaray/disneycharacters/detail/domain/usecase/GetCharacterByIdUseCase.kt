package com.jorgesanaguaray.disneycharacters.detail.domain.usecase

import com.jorgesanaguaray.disneycharacters.core.domain.Character
import com.jorgesanaguaray.disneycharacters.detail.domain.DetailRepository

/**
 * Created by Jorge Sanaguaray
 */

class GetCharacterByIdUseCase(

    private val detailRepository: DetailRepository

) {

    suspend operator fun invoke(id: Int): Result<Character> {
        return detailRepository.getCharacterById(id)
    }

}