package beka.codes.extra.core.mvi

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class MviViewModelTest {

    private data class CounterState(val count: Int = 0) : UiState

    private sealed interface CounterIntent : UiIntent {
        data object Increment : CounterIntent
        data object Submit : CounterIntent
    }

    private data class CounterEffect(val submitted: Int) : UiEffect

    private class CounterViewModel : MviViewModel<CounterState, CounterIntent, CounterEffect>(CounterState()) {
        override fun onIntent(intent: CounterIntent) {
            when (intent) {
                CounterIntent.Increment -> setState { copy(count = count + 1) }
                CounterIntent.Submit -> sendEffect(CounterEffect(currentState.count))
            }
        }
    }

    @Test
    fun intentsAreReducedIntoState() {
        val vm = CounterViewModel()
        vm.onIntent(CounterIntent.Increment)
        vm.onIntent(CounterIntent.Increment)
        assertEquals(CounterState(count = 2), vm.state.value)
    }

    @Test
    fun effectsAreDeliveredEvenWhenSentBeforeCollection() = runTest {
        val vm = CounterViewModel()
        vm.onIntent(CounterIntent.Increment)
        vm.onIntent(CounterIntent.Submit)
        assertEquals(CounterEffect(submitted = 1), vm.effects.first())
    }
}
