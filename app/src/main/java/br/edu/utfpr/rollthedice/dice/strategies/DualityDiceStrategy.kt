package br.edu.utfpr.rollthedice.dice.strategies

import br.edu.utfpr.rollthedice.dice.models.DiceResult

class DualityDiceStrategy : DiceStrategy {
    override val sides: Int = 12
    override val type: String = "Duality"

    override fun roll(): DiceResult {
        val resultHope = (1..sides).random()
        val resultFear = (1..sides).random()
        val outcome = when {
            resultHope == resultFear -> "Critical!"
            resultHope > resultFear -> "With hope!"
            else -> "With fear!"
        }
        val displayValue = "$resultHope + $resultFear = ${resultHope + resultFear} - $outcome"
        return DiceResult(
            value = resultHope + resultFear,
            displayValue = displayValue,
            sides = sides,
            type = type
        )
    }
}