package dice.models

import br.edu.utfpr.rollthedice.dice.models.DicePool
import br.edu.utfpr.rollthedice.dice.repositories.DiceRepository
import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class DicePoolTest {

    @Before
    fun setUp() {
        DicePool.reset()
    }

    @Test
    fun `DicePool should be a singleton object`() {
        // When
        val instance1 = DicePool
        val instance2 = DicePool

        // Then
        assertSame("DicePool should be a singleton", instance1, instance2)
    }

    @Test
    fun `pool should be initialized lazily`() {
        // Given - We haven't accessed the pool yet

        // When - We access it for the first time
        val repository = DicePool.pool

        // Then
        assertNotNull("Pool should not be null", repository)
    }

    @Test
    fun `pool should return the same instance on multiple accesses`() {
        // When
        val repository1 = DicePool.pool
        val repository2 = DicePool.pool
        val repository3 = DicePool.pool

        // Then
        assertSame("Multiple accesses should return same instance", repository1, repository2)
        assertSame("Multiple accesses should return same instance", repository2, repository3)
        assertSame("Multiple accesses should return same instance", repository1, repository3)
    }

    @Test
    fun `pool should be functional repository`() {
        // Given
        val repository = DicePool.pool

        // When - Test basic repository functionality
        repository.addStandardDice(6, 2)
        val totalCount = repository.getTotalDiceCount()
        val allDice = repository.getAllDice()

        // Then
        assertEquals("Should have 2 dice", 2, totalCount)
        assertEquals("Should have 2 dice in list", 2, allDice.size)
    }

    @Test
    fun `pool should handle multiple operations correctly`() {
        // Given
        val repository = DicePool.pool

        // When - Perform multiple operations
        repository.addStandardDice(6, 1)
        repository.addDualityDice(1)
        val rollResults = repository.rollAll()
        val diceCountByType = repository.getDiceCountByType()

        // Then
        assertEquals("Should have 2 dice total", 2, repository.getTotalDiceCount())
        assertEquals("Should have 2 roll results", 2, rollResults.size)
        assertEquals("Should have 1 D6", 1, diceCountByType["D6"])
        assertEquals("Should have 1 Duality", 1, diceCountByType["Duality"])
    }

    @Test
    fun `pool should maintain state across operations`() {
        // Given
        val repository = DicePool.pool
        repository.clearPool() // Start fresh

        // When - Add dice and verify state is maintained
        repository.addStandardDice(20, 1)
        val countAfterFirstAdd = repository.getTotalDiceCount()

        repository.addDualityDice(2)
        val countAfterSecondAdd = repository.getTotalDiceCount()

        val finalDice = repository.getAllDice()

        // Then
        assertEquals("Should have 1 dice after first add", 1, countAfterFirstAdd)
        assertEquals("Should have 3 dice after second add", 3, countAfterSecondAdd)
        assertEquals("Should have 3 dice in final list", 3, finalDice.size)
    }
}