package beka.codes.extra.core.mvi

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update

/** What the screen renders. Must be immutable. */
interface UiState

/** What the user (or the system) did. The only input to a [MviViewModel]. */
interface UiIntent

/** A one-off event the screen handles once, such as navigation or a snackbar. */
interface UiEffect

/**
 * Base for every screen ViewModel.
 *
 * Data flows one way: the screen sends [I] through [onIntent], the ViewModel reduces it into a new [S]
 * on [state] and, for one-off work, emits an [E] on [effects].
 */
abstract class MviViewModel<S : UiState, I : UiIntent, E : UiEffect>(initialState: S) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state.asStateFlow()

    private val _effects = Channel<E>(Channel.BUFFERED)

    /** Each effect is delivered to a single collector, once. */
    val effects: Flow<E> = _effects.receiveAsFlow()

    protected val currentState: S get() = _state.value

    abstract fun onIntent(intent: I)

    protected fun setState(reducer: S.() -> S) {
        _state.update(reducer)
    }

    protected fun sendEffect(effect: E) {
        _effects.trySend(effect)
    }

    override fun onCleared() {
        _effects.close()
        super.onCleared()
    }
}
