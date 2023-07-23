package com.jorgesanaguaray.disneycharacters.core.data.mapper

import com.jorgesanaguaray.disneycharacters.core.domain.Character
import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterEntity
import com.jorgesanaguaray.disneycharacters.core.data.remote.dto.CharacterDto

/**
 * Created by Jorge Sanaguaray
 */

fun CharacterDto.toDatabase(): CharacterEntity {
    return CharacterEntity(name = name)
}

fun CharacterEntity.toDomain(): Character {
    return Character(name = name)
}