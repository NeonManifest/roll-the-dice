package dice.repositories

import br.edu.utfpr.rollthedice.dice.repositories.DefaultDiceRepository
import br.edu.utfpr.rollthedice.dice.strategies.StandardDiceStrategy
import org.junit.Test
import org.junit.Assert.*
import org.junit.Before

class DefaultDiceRepositoryTest {

    private lateinit var repository: DefaultDiceRepository

    @Before
    fun setUp() {
        repository = DefaultDiceRepository()
    }

    @Test
    fun `addStandardDice should add correct number of dice`() {
        // When
        repository.addStandardDice(6, 3)

        // Then
        assertEquals(3, repository.getTotalDiceCount())
        assertEquals(3, repository.getStandardDiceCount()[6])
    }

    @Test
    fun `addDualityDice should add duality dice`() {
        // When
        repository.addDualityDice(2)

        // Then
        assertEquals(2, repository.getTotalDiceCount())
        assertEquals(2, repository.getDualityDiceCount())
    }

    @Test
    fun `addDiceWithStrategy should add custom strategy dice`() {
        // Given
        val customStrategy = StandardDiceStrategy(4)

        // When
        repository.addDiceWithStrategy(customStrategy, 2)

        // Then
        assertEquals(2, repository.getTotalDiceCount())
        assertEquals(2, repository.getStandardDiceCount()[4])
    }

    @Test
    fun `clearPool should remove all dice`() {
        // Given
        repository.addStandardDice(6, 2)
        repository.addDualityDice(1)

        // When
        repository.clearPool()

        // Then
        assertEquals(0, repository.getTotalDiceCount())
        assertEquals(0, repository.getAllDice().size)
    }

    @Test
    fun `rollAll should return results for all dice`() {
        // Given
        repository.addStandardDice(6, 1)
        repository.addDualityDice(1)

        // When
        val results = repository.rollAll()

        // Then
        assertEquals(2, results.size)
        // Should have one standard and one duality result
        val standardResults = results.count { it.type == "D6" }
        val dualityResults = results.count { it.type == "Duality" }
        assertEquals(1, standardResults)
        assertEquals(1, dualityResults)
    }

    @Test
    fun `getDiceCountByType should return correct counts`() {
        // Given
        repository.addStandardDice(6, 2)
        repository.addStandardDice(20, 1)
        repository.addDualityDice(3)

        // When
        val counts = repository.getDiceCountByType()

        // Then
        assertEquals(2, counts["D6"])
        assertEquals(1, counts["D20"])
        assertEquals(3, counts["Duality"])
    }

    @Test
    fun `removeDice should remove specific dice`() {
        // Given
        repository.addStandardDice(6, 2)
        val allDice = repository.getAllDice()
        val diceToRemove = allDice.first()

        // When
        repository.removeDice(diceToRemove)

        // Then
        assertEquals(1, repository.getTotalDiceCount())
    }
}