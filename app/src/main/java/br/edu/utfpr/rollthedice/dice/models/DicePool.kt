package br.edu.utfpr.rollthedice.dice.models

import br.edu.utfpr.rollthedice.dice.repositories.DefaultDiceRepository
import br.edu.utfpr.rollthedice.dice.repositories.DiceRepository

object DicePool {
    private var _instance: DiceRepository? = null

    val pool: DiceRepository
        get() {
            if (_instance == null) {
                _instance = DefaultDiceRepository()
            }
            return _instance!!
        }

    // Test-only method to reset the singleton
    fun reset() {
        _instance = null
    }
}