package dice.models

import br.edu.utfpr.rollthedice.dice.models.Dice
import br.edu.utfpr.rollthedice.dice.strategies.DualityDiceStrategy
import br.edu.utfpr.rollthedice.dice.strategies.StandardDiceStrategy
import org.junit.Test
import org.junit.Assert.*

class DiceTest {

    @Test
    fun `Dice should delegate properties to strategy`() {
        // Given
        val strategy = StandardDiceStrategy(8)

        // When
        val dice = Dice(strategy)

        // Then
        assertEquals(8, dice.sides)
        assertEquals("D8", dice.type)
    }

    @Test
    fun `roll should use strategy roll method`() {
        // Given
        val strategy = StandardDiceStrategy(6)
        val dice = Dice(strategy)

        // When
        val result = dice.roll()

        // Then
        assertTrue(result.value in 1..6)
        assertEquals(result.value.toString(), result.displayValue)
    }

    @Test
    fun `Dice with DualityStrategy should work correctly`() {
        // Given
        val strategy = DualityDiceStrategy()
        val dice = Dice(strategy)

        // When
        val result = dice.roll()

        // Then
        assertEquals(12, dice.sides)
        assertEquals("Duality", dice.type)
        assertTrue(result.value in 2..24)
    }
}