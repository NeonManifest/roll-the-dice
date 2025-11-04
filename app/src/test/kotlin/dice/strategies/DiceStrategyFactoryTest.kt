package dice.strategies

import br.edu.utfpr.rollthedice.dice.factories.DiceStrategyFactory
import br.edu.utfpr.rollthedice.dice.strategies.DualityDiceStrategy
import br.edu.utfpr.rollthedice.dice.strategies.StandardDiceStrategy
import org.junit.Test
import org.junit.Assert.*

class DiceStrategyFactoryTest {

    @Test
    fun `createStandard should return StandardDiceStrategy with correct sides`() {
        // When
        val strategy = DiceStrategyFactory.createStandard(6)

        // Then
        assertTrue(strategy is StandardDiceStrategy)
        assertEquals(6, strategy.sides)
        assertEquals("D6", strategy.type)
    }

    @Test
    fun `createDuality should return DualityDiceStrategy`() {
        // When
        val strategy = DiceStrategyFactory.createDuality()

        // Then
        assertTrue(strategy is DualityDiceStrategy)
        assertEquals(12, strategy.sides)
        assertEquals("Duality", strategy.type)
    }
}