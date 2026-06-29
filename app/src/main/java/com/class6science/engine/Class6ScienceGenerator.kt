package com.class6science.engine

import com.class6science.domain.model.Difficulty
import com.class6science.domain.model.GenerationProfile
import com.class6science.domain.model.Class6ScienceLevel

object Class6ScienceGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): Class6ScienceLevel {
        val lessonIndex = resolveLessonIndex(levelNumber, generationProfile)
        return buildLevel(seed, levelNumber, difficulty, lessonIndex, isEndless = difficulty == Difficulty.ENDLESS)
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class6ScienceLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Class 6 Science Level\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun buildLevel(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        lessonIndex: Int,
        isTutorial: Boolean = false,
        isEndless: Boolean = false,
        isReview: Boolean = false
    ): Class6ScienceLevel {
        val lesson = ScienceLessonBank.byIndex(lessonIndex)
        return Class6ScienceLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lesson = lesson,
            isTutorial = isTutorial,
            isEndless = isEndless,
            isReview = isReview
        )
    }

    private fun resolveLessonIndex(levelNumber: Int, profile: GenerationProfile): Int {
        val base = (levelNumber - 1).coerceAtLeast(0) % ScienceLessonBank.all.size
        return (base + profile.lessonOffsetModifier).coerceIn(0, ScienceLessonBank.all.lastIndex)
    }
}
