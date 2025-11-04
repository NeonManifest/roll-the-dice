package br.edu.utfpr.rollthedice.dice.factories

import br.edu.utfpr.rollthedice.dice.strategies.DiceStrategy
import br.edu.utfpr.rollthedice.dice.strategies.DualityDiceStrategy
import br.edu.utfpr.rollthedice.dice.strategies.StandardDiceStrategy

object DiceStrategyFactory {
    fun createStandard(sides: Int): DiceStrategy = StandardDiceStrategy(sides)
    fun createDuality(): DiceStrategy = DualityDiceStrategy()
}