package `in`.appworkd.rakeshdemo.ui.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import `in`.appworkd.rakeshdemo.domain.Holding
import `in`.appworkd.rakeshdemo.domain.usecase.GetHoldingsUseCase
import `in`.appworkd.rakeshdemo.utils.NetworkMonitor
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HoldingsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var useCase: GetHoldingsUseCase
    private lateinit var networkMonitor: NetworkMonitor

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        useCase = mockk()
        networkMonitor = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }


    // ---------------------------------------------------------------------------
    //  TEST 1: NETWORK STATE UPDATES isOnline FLAG
    // ---------------------------------------------------------------------------
    @Test
    fun `viewModel updates isOnline when network state changes`() = runTest {

        val networkFlow = MutableSharedFlow<Boolean>()
        every { networkMonitor.observe() } returns networkFlow

        val vm = HoldingsViewModel(useCase, networkMonitor)

        vm.ui.test {

            skipItems(1)    // skip initial state (isLoading = true)

            // Emit OFFLINE
            networkFlow.emit(false)
            advanceUntilIdle()

            val offlineState = awaitItem()
            assertThat(offlineState.isOnline).isFalse()

            // Emit ONLINE
            networkFlow.emit(true)
            advanceUntilIdle()

            val onlineState = awaitItem()
            assertThat(onlineState.isOnline).isTrue()

            cancelAndConsumeRemainingEvents()
        }
    }


    // ---------------------------------------------------------------------------
    //  TEST 2: LOAD() SUCCESS SCENARIO
    // ---------------------------------------------------------------------------
    @Test
    fun `load() sets loading then success state`() = runTest {

        val holdings = listOf(
            Holding("AAPL", qty = 10, ltp = 200.0, avgPrice = 150.0, close = 190.0)
        )

        val networkFlow = MutableSharedFlow<Boolean>()
        every { networkMonitor.observe() } returns networkFlow

        coEvery { useCase() } returns holdings

        val vm = HoldingsViewModel(useCase, networkMonitor)

        vm.ui.test {

            // Initial loading state
            val initial = awaitItem()
            assertThat(initial.isLoading).isTrue()

            // Run load()
            advanceUntilIdle()

            val loaded = awaitItem()
            assertThat(loaded.isLoading).isFalse()
            assertThat(loaded.error).isNull()
            assertThat(loaded.holdings).isEqualTo(holdings)
            assertThat(loaded.summary).isNotNull()

            cancelAndConsumeRemainingEvents()
        }
    }


    // ---------------------------------------------------------------------------
    //  TEST 3: LOAD() FAILURE SCENARIO
    // ---------------------------------------------------------------------------
    @Test
    fun `load() sets error state when repository throws exception`() = runTest {

        val networkFlow = MutableSharedFlow<Boolean>()
        every { networkMonitor.observe() } returns networkFlow

        coEvery { useCase() } throws RuntimeException("API failed")

        val vm = HoldingsViewModel(useCase, networkMonitor)

        vm.ui.test {

            awaitItem() // initial loading

            advanceUntilIdle()

            val errorState = awaitItem()

            assertThat(errorState.isLoading).isFalse()
            assertThat(errorState.error).isEqualTo("API failed")
            assertThat(errorState.holdings).isEmpty()

            cancelAndConsumeRemainingEvents()
        }
    }
}

