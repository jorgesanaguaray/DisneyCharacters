package com.jorgesanaguaray.disneycharacters.core.data.remote

import com.jorgesanaguaray.disneycharacters.core.data.remote.dto.Response
import retrofit2.http.GET

/**
 * Created by Jorge Sanaguaray
 */

interface CharacterApi {

    @GET("character")
    suspend fun getCharacters(): Response

}