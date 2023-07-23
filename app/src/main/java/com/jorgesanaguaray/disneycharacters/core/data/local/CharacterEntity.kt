package com.jorgesanaguaray.disneycharacters.core.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Created by Jorge Sanaguaray
 */

@Entity
data class CharacterEntity(

    @PrimaryKey
    val id: Int,
    val name: String,
    val image: String

)