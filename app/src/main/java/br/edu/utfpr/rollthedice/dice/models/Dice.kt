package br.edu.utfpr.rollthedice.dice.models

import br.edu.utfpr.rollthedice.dice.strategies.DiceStrategy

class Dice(private val strategy: DiceStrategy) {
    val sides: Int get() = strategy.sides
    val type: String get() = strategy.type

    fun roll(): DiceResult {
        return strategy.roll()
    }
}