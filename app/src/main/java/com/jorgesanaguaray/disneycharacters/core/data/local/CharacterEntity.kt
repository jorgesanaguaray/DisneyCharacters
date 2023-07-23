package com.jorgesanaguaray.disneycharacters.core.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Created by Jorge Sanaguaray
 */

@Entity
data class CharacterEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val name: String

)