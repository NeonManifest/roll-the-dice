package br.edu.utfpr.rollthedice.dice.strategies

import br.edu.utfpr.rollthedice.dice.models.DiceResult

interface DiceStrategy {
    fun roll(): DiceResult
    val sides: Int
    val type: String
}