package dice.models

import br.edu.utfpr.rollthedice.dice.models.DiceResult
import org.junit.Test
import org.junit.Assert.*

class DiceResultTest {

    @Test
    fun `DiceResult should store all properties correctly`() {
        // Given
        val value = 8
        val displayValue = "6 + 2 = 8 - With hope!"
        val sides = 12
        val type = "Duality"

        // When
        val diceResult = DiceResult(
            value = value,
            displayValue = displayValue,
            sides = sides,
            type = type
        )

        // Then
        assertEquals(8, diceResult.value)
        assertEquals("6 + 2 = 8 - With hope!", diceResult.displayValue)
        assertEquals(12, diceResult.sides)
        assertEquals("Duality", diceResult.type)
        assertTrue(diceResult.timestamp > 0) // Should be automatically set
    }

    @Test
    fun `DiceResult should use provided timestamp`() {
        // Given
        val customTimestamp = 123456789L

        // When
        val diceResult = DiceResult(
            value = 6,
            displayValue = "6",
            sides = 6,
            type = "D6",
            timestamp = customTimestamp
        )

        // Then
        assertEquals(customTimestamp, diceResult.timestamp)
    }
}