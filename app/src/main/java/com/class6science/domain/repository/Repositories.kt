package com.class6science.domain.repository

import com.class6science.domain.model.Achievement
import com.class6science.domain.model.ChallengeRecord
import com.class6science.domain.model.ChallengeType
import com.class6science.domain.model.Class6ScienceGame
import com.class6science.domain.model.Class6ScienceLevel
import com.class6science.domain.model.Difficulty
import com.class6science.domain.model.EconomyState
import com.class6science.domain.model.PuzzleProfile
import com.class6science.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class6ScienceGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class6ScienceGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class6ScienceGame?
    suspend fun createEndlessGame(wave: Int): Class6ScienceGame
    suspend fun saveGame(game: Class6ScienceGame): Long
    suspend fun getGame(gameId: Long): Class6ScienceGame?
    suspend fun getInProgressGame(): Class6ScienceGame?
    fun observeInProgressGame(): Flow<Class6ScienceGame?>
    suspend fun completeGame(game: Class6ScienceGame): Class6ScienceGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class6ScienceLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class6ScienceGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class6ScienceGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class6ScienceGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class6science.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class6science.domain.model.UserPreferences) -> com.class6science.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
