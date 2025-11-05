package br.edu.utfpr.rollthedice.dice.repositories

import br.edu.utfpr.rollthedice.dice.models.Dice
import br.edu.utfpr.rollthedice.dice.models.DiceResult
import br.edu.utfpr.rollthedice.dice.strategies.DiceStrategy

interface DiceRepository {
    fun addStandardDice(sides: Int, count: Int = 1)
    fun addDualityDice(count: Int = 1)
    fun addDiceWithStrategy(strategy: DiceStrategy, count: Int = 1)
    fun removeDice(dice: Dice)
    fun clearPool()
    fun rollAll(): List<DiceResult>
    fun getTotalDiceCount(): Int
    fun getDiceCountByType(): Map<String, Int>
    fun getStandardDiceCount(): Map<Int, Int>
    fun getDualityDiceCount(): Int
    fun getAllDice(): List<Dice>
    fun rollSingle(index: Int): DiceResult
}