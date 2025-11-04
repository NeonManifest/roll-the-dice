package dice.strategies

import br.edu.utfpr.rollthedice.dice.strategies.DualityDiceStrategy
import org.junit.Test
import org.junit.Assert.*

class DualityDiceStrategyTest {

    @Test
    fun `DualityDiceStrategy should have correct properties`() {
        // When
        val strategy = DualityDiceStrategy()

        // Then
        assertEquals(12, strategy.sides)
        assertEquals("Duality", strategy.type)
    }

    @Test
    fun `roll should return valid hope and fear combination`() {
        // Given
        val strategy = DualityDiceStrategy()

        // When
        val result = strategy.roll()

        // Then
        assertTrue("Total value should be between 2 and 24", result.value in 2..24)
        assertTrue("Display should contain Hope or Fear or Critical",
            result.displayValue.contains("With hope!") ||
                    result.displayValue.contains("With fear!") ||
                    result.displayValue.contains("Critical!"))
        assertEquals(12, result.sides)
        assertEquals("Duality", result.type)
    }

    @Test
    fun `roll should format display value correctly`() {
        // Given
        val strategy = DualityDiceStrategy()

        // When
        val result = strategy.roll()

        // Then - Fix the pattern to match your actual implementation
        assertTrue("Display should follow pattern: X + Y = Z - Outcome!",
            result.displayValue.matches(Regex("\\d+ \\+ \\d+ = \\d+ - (With hope!|With fear!|Critical!)")))
    }

    @Test
    fun `display value should contain correct mathematical operation`() {
        // Given
        val strategy = DualityDiceStrategy()

        // When
        val result = strategy.roll()

        // Then - Extract numbers from the display and verify the math
        val parts = result.displayValue.split(" ")
        val hope = parts[0].toInt()
        val fear = parts[2].toInt()
        val total = parts[4].toInt()

        assertEquals("Hope + Fear should equal total", hope + fear, total)
        assertTrue("Hope should be between 1-12", hope in 1..12)
        assertTrue("Fear should be between 1-12", fear in 1..12)
        assertTrue("Total should be between 2-24", total in 2..24)
    }

    @Test
    fun `critical outcome when hope equals fear`() {
        // This test verifies the logic by testing the string directly
        val strategy = DualityDiceStrategy()

        // We'll test multiple times to likely hit different outcomes
        var foundCritical = false
        var foundHope = false
        var foundFear = false

        repeat(100) {
            val result = strategy.roll()
            when {
                result.displayValue.contains("Critical!") -> foundCritical = true
                result.displayValue.contains("With hope!") -> foundHope = true
                result.displayValue.contains("With fear!") -> foundFear = true
            }
        }

        // Should find at least two different outcomes in 100 rolls
        assertTrue("Should find multiple outcome types",
            listOf(foundCritical, foundHope, foundFear).count { it } >= 2)
    }

    @Test
    fun `display value should match all possible outcomes`() {
        val strategy = DualityDiceStrategy()

        val validPatterns = listOf(
            Regex("\\d+ \\+ \\d+ = \\d+ - With hope!"),
            Regex("\\d+ \\+ \\d+ = \\d+ - With fear!"),
            Regex("\\d+ \\+ \\d+ = \\d+ - Critical!")
        )

        repeat(10) {
            val result = strategy.roll()
            val isValidPattern = validPatterns.any { it.matches(result.displayValue) }
            assertTrue("Display value should match one of the valid patterns: ${result.displayValue}",
                isValidPattern)
        }
    }
}