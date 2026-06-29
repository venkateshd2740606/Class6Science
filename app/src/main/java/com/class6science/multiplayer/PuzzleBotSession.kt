package com.class6science.multiplayer

import com.class6science.domain.model.Class6ScienceGame
import com.class6science.domain.model.Difficulty
import com.class6science.domain.model.ScienceStepMode
import com.class6science.domain.model.MultiplayerMode
import com.class6science.domain.model.MultiplayerSession
import com.class6science.engine.Class6ScienceEngine
import com.class6science.engine.Class6ScienceGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class6ScienceGame? = null
    private var botGame: Class6ScienceGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class6ScienceGenerator.generate(seed, 1, difficulty)
        val game = Class6ScienceEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class6ScienceGame? = playerGame

    fun applyPlayerAction(game: Class6ScienceGame, action: (Class6ScienceGame) -> Class6ScienceGame): Class6ScienceGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class6ScienceGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            ScienceStepMode.STORY -> {
                if (Class6ScienceEngine.canNextStoryLine(game)) {
                    Class6ScienceEngine.nextStoryLine(game)
                } else {
                    Class6ScienceEngine.nextStep(game)
                }
            }
            ScienceStepMode.QUIZ -> {
                val answer = Class6ScienceEngine.botQuizAnswer(game) ?: return game
                val answered = Class6ScienceEngine.selectQuizAnswer(game, answer)
                if (answered.lastAnswerCorrect == true) Class6ScienceEngine.nextStep(answered) else answered
            }
            ScienceStepMode.STICKER -> Class6ScienceEngine.collectSticker(game)
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class6ScienceGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class6ScienceEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
