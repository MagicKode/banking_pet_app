import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

abstract class BaseViewModel<State, Event, Effect> : ViewModel() {

    private val _uiState by lazy {
        MutableStateFlow(produceInitialState())
    }

    val uiState: StateFlow<State> by lazy {
        _uiState
    }

    private val _effectsFlow = MutableSharedFlow<Effect>()
    val effectsFlow: Flow<Effect> = _effectsFlow

    protected abstract fun produceInitialState(): State

    fun handleEvent(event: Event) = viewModelScope.launch {
        val state = uiState.value
        handleEvent(event, state)
    }

    protected abstract fun handleEvent(event: Event, state: State)

    protected fun setState(reduce: State.() -> State) {
        runBlocking {
            _uiState.emit(_uiState.value.reduce())
        }
    }

    protected fun sendEffect(effect: Effect) {
        viewModelScope.launch {
            _effectsFlow.subscriptionCount
                .filter { it > 0 }
                .take(1)
                .collect {
                    _effectsFlow.emit(effect)
                }
        }
    }
}
