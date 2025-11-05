package br.edu.utfpr.rollthedice.dice.repositories

import br.edu.utfpr.rollthedice.dice.models.Dice
import br.edu.utfpr.rollthedice.dice.strategies.DiceStrategy
import br.edu.utfpr.rollthedice.dice.strategies.StandardDiceStrategy
import br.edu.utfpr.rollthedice.dice.strategies.DualityDiceStrategy
import br.edu.utfpr.rollthedice.dice.models.DiceResult


class DefaultDiceRepository : DiceRepository {
    private val _diceList = mutableListOf<Dice>()

    override fun getAllDice(): List<Dice> = _diceList.toList()

    override fun addStandardDice(sides: Int, count: Int) {
        repeat(count) {
            _diceList.add(Dice(StandardDiceStrategy(sides)))
        }
    }

    override fun addDualityDice(count: Int) {
        repeat(count) {
            _diceList.add(Dice(DualityDiceStrategy()))
        }
    }

    override fun addDiceWithStrategy(strategy: DiceStrategy, count: Int) {
        repeat(count) {
            _diceList.add(Dice(strategy))
        }
    }

    override fun removeDice(dice: Dice) {
        _diceList.remove(dice)
    }

    override fun clearPool() {
        _diceList.clear()
    }

    override fun rollAll(): List<DiceResult> {
        return _diceList.map { it.roll() }
    }

    override fun getTotalDiceCount(): Int = _diceList.size

    override fun getDiceCountByType(): Map<String, Int> {
        return _diceList.groupingBy { it.type }.eachCount()
    }

    override fun getStandardDiceCount(): Map<Int, Int> {
        return _diceList
            .filter { it.type.startsWith("D") && it.type != "Duality" }
            .groupingBy { it.sides }
            .eachCount()
    }

    override fun getDualityDiceCount(): Int {
        return _diceList.count { it.type == "Duality" }
    }

    override fun rollSingle(index: Int): DiceResult {
        if (index < 0 || index >= _diceList.size) {
            throw IndexOutOfBoundsException("No dice at index $index")
        }
        return _diceList[index].roll()
    }
}
