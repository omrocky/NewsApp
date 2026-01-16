package `in`.appworkd.rakeshdemo.domain.usecase

import com.google.common.truth.Truth.assertThat
import `in`.appworkd.rakeshdemo.domain.Holding
import `in`.appworkd.rakeshdemo.domain.repo.HoldingsRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetHoldingsUseCaseTest {

    private val repo: HoldingsRepository = mockk()
    private val useCase = GetHoldingsUseCase(repo)

    @Test
    fun `usecase returns holdings list when repo succeeds`() = runTest {

        val mockHoldings = listOf(
            Holding("AAPL", qty = 5, ltp = 200.0, avgPrice = 150.0, close = 190.0)
        )

        coEvery { repo.fetchHoldings() } returns mockHoldings

        val result = useCase()

        assertThat(result).isEqualTo(mockHoldings)
        assertThat(result.size).isEqualTo(1)
        assertThat(result.first().symbol).isEqualTo("AAPL")
    }

    @Test(expected = RuntimeException::class)
    fun `usecase throws exception when repo throws`() = runTest {

        coEvery { repo.fetchHoldings() } throws RuntimeException("Repo error")

        useCase() // should throw
    }
}
