package br.edu.utfpr.rollthedice.dice.strategies

import br.edu.utfpr.rollthedice.dice.models.DiceResult

class StandardDiceStrategy(override val sides: Int) : DiceStrategy {
    override val type: String = "D$sides"

    override fun roll(): DiceResult {
        val result = (1..sides).random()
        return DiceResult(
            value = result,
            displayValue = result.toString(),
            sides = sides,
            type = type
        )
    }
}