package com.class6science.engine

import com.class6science.domain.model.Difficulty

object TutorialLevels {

    val all = (0 until 3).map { index ->
        Class6ScienceGenerator.buildLevel(
            seed = index + 1L,
            levelNumber = index + 1,
            difficulty = Difficulty.BEGINNER,
            lessonIndex = index,
            isTutorial = true
        )
    }

    fun getTutorialLevel(index: Int) = all.getOrNull(index)
}
