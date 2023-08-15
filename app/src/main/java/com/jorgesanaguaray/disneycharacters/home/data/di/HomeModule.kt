package com.jorgesanaguaray.disneycharacters.home.data.di

import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterDao
import com.jorgesanaguaray.disneycharacters.core.data.remote.CharacterApi
import com.jorgesanaguaray.disneycharacters.home.data.HomeRepositoryImpl
import com.jorgesanaguaray.disneycharacters.home.domain.HomeRepository
import com.jorgesanaguaray.disneycharacters.home.domain.usecase.GetCharactersUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Created by Jorge Sanaguaray
 */

@Module
@InstallIn(SingletonComponent::class)
object HomeModule {

    @Provides
    @Singleton
    fun provideHomeRepository(characterApi: CharacterApi, characterDao: CharacterDao): HomeRepository {
        return HomeRepositoryImpl(characterApi, characterDao)
    }

    @Provides
    @Singleton
    fun provideGetCharactersUseCase(homeRepository: HomeRepository): GetCharactersUseCase {
        return GetCharactersUseCase(homeRepository)
    }

}