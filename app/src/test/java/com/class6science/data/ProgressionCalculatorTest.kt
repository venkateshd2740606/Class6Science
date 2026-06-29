package com.class6science.data

import com.class6science.domain.model.Difficulty
import com.class6science.domain.model.GameStatus
import com.class6science.engine.Class6ScienceEngine
import com.class6science.engine.Class6ScienceGenerator
import com.class6science.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class6ScienceGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class6ScienceEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class6ScienceGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class6ScienceEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class6ScienceEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
