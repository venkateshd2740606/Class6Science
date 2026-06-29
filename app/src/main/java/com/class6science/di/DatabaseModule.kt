package com.class6science.di

import android.content.Context
import androidx.room.Room
import com.class6science.data.local.database.Class6ScienceDatabase
import com.class6science.data.local.database.dao.AchievementDao
import com.class6science.data.local.database.dao.ChallengeDao
import com.class6science.data.local.database.dao.EconomyDao
import com.class6science.data.local.database.dao.GameDao
import com.class6science.data.local.database.dao.ProfileDao
import com.class6science.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class6ScienceDatabase =
        Room.databaseBuilder(context, Class6ScienceDatabase::class.java, "class6science.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class6ScienceDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class6ScienceDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class6ScienceDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class6ScienceDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class6ScienceDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class6ScienceDatabase): ProfileDao = db.profileDao()
}
