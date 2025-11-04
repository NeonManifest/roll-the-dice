package dice.repositories

import br.edu.utfpr.rollthedice.dice.repositories.DefaultDiceRepository
import br.edu.utfpr.rollthedice.dice.repositories.DiceRepository
import org.junit.Test
import org.junit.Assert.*

/**
 * Abstract test class that can be used to test any implementation
 * of DiceRepository. This ensures all implementations follow the contract.
 */
abstract class DiceRepositoryTest {

    abstract fun createRepository(): DiceRepository

    @Test
    open fun `repository should start empty`() {
        // Given
        val repository = createRepository()

        // Then
        assertEquals(0, repository.getTotalDiceCount())
        assertTrue(repository.getAllDice().isEmpty())
    }

    @Test
    open fun `adding dice should increase count`() {
        // Given
        val repository = createRepository()

        // When
        repository.addStandardDice(6, 2)

        // Then
        assertEquals(2, repository.getTotalDiceCount())
    }
}

// Concrete test for DefaultDiceRepository
class DefaultDiceRepositoryContractTest : DiceRepositoryTest() {
    override fun createRepository(): DiceRepository = DefaultDiceRepository()
}