package com.class6science.di

import com.class6science.data.repository.ChallengeRepositoryImpl
import com.class6science.data.repository.GameRepositoryImpl
import com.class6science.data.repository.PreferencesRepositoryImpl
import com.class6science.data.repository.ProgressionRepositoryImpl
import com.class6science.domain.repository.ChallengeRepository
import com.class6science.domain.repository.GameRepository
import com.class6science.domain.repository.PreferencesRepository
import com.class6science.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
