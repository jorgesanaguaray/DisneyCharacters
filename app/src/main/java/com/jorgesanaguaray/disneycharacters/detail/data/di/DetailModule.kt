package com.jorgesanaguaray.disneycharacters.detail.data.di

import com.jorgesanaguaray.disneycharacters.core.data.local.CharacterDao
import com.jorgesanaguaray.disneycharacters.detail.data.DetailRepositoryImpl
import com.jorgesanaguaray.disneycharacters.detail.domain.DetailRepository
import com.jorgesanaguaray.disneycharacters.detail.domain.usecase.GetCharacterByIdUseCase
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
object DetailModule {

    @Provides
    @Singleton
    fun provideDetailRepository(characterDao: CharacterDao): DetailRepository {
        return DetailRepositoryImpl(characterDao)
    }

    @Provides
    @Singleton
    fun provideGetCharacterByIdUseCase(detailRepository: DetailRepository): GetCharacterByIdUseCase {
        return GetCharacterByIdUseCase(detailRepository)
    }

}