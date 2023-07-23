package com.jorgesanaguaray.disneycharacters.core.data.di

import android.app.Application
import androidx.room.Room
import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterDao
import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterDatabase
import com.jorgesanaguaray.disneycharacters.core.data.remote.CharacterApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

/**
 * Created by Jorge Sanaguaray
 */

@Module
@InstallIn(SingletonComponent::class)
object CoreModule {

    @Provides
    @Singleton
    fun provideCharacterApi(): CharacterApi {

        return Retrofit
            .Builder()
            .baseUrl("https://api.disneyapi.dev/")
            .addConverterFactory(MoshiConverterFactory.create())
            .client(OkHttpClient.Builder().build())
            .build()
            .create(CharacterApi::class.java)

    }

    @Provides
    @Singleton
    fun provideCharacterDao(application: Application): CharacterDao {

        val characterDatabase = Room.databaseBuilder(application, CharacterDatabase::class.java, "CharacterDatabase.db").build()
        return characterDatabase.characterDao

    }

}