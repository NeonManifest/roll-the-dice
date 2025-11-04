package dice.strategies

import br.edu.utfpr.rollthedice.dice.strategies.StandardDiceStrategy
import org.junit.Test
import org.junit.Assert.*

class StandardDiceStrategyTest {

    @Test
    fun `StandardDiceStrategy should have correct properties`() {
        // Given
        val sides = 20

        // When
        val strategy = StandardDiceStrategy(sides)

        // Then
        assertEquals(20, strategy.sides)
        assertEquals("D20", strategy.type)
    }

    @Test
    fun `roll should return result within valid range`() {
        // Given
        val strategy = StandardDiceStrategy(6)

        // When
        val result = strategy.roll()

        // Then
        assertTrue("Value should be between 1 and 6", result.value in 1..6)
        assertEquals(result.value.toString(), result.displayValue)
        assertEquals(6, result.sides)
        assertEquals("D6", result.type)
    }

    @Test
    fun `multiple rolls should produce different results`() {
        // Given
        val strategy = StandardDiceStrategy(100) // Large range to avoid collisions
        val results = mutableSetOf<Int>()

        // When
        repeat(10) {
            results.add(strategy.roll().value)
        }

        // Then - with 100 sides, we should get different results
        assertTrue("Should have multiple different results", results.size > 1)
    }
}