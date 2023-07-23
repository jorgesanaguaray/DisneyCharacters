package com.jorgesanaguaray.disneycharacters.core.data.mapper

import com.jorgesanaguaray.disneycharacters.core.domain.Character
import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterEntity
import com.jorgesanaguaray.disneycharacters.core.data.remote.dto.CharacterDto

/**
 * Created by Jorge Sanaguaray
 */

fun CharacterDto.toDatabase(): CharacterEntity {

    return CharacterEntity(
        id = _id,
        name = name,
        image = imageUrl
    )

}

fun CharacterEntity.toDomain(): Character {

    return Character(
        id = id,
        name = name,
        image = image
    )

}