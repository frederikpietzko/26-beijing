package backingfields

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

open class ViewModel

data class FeedState(val items: List<String> = emptyList(), val loading: Boolean = false)

class FeedViewModelBefore : ViewModel() {
    private val _state = MutableStateFlow(FeedState())
    val state: StateFlow<FeedState> get() = _state

    fun refresh() {
        _state.update { it.copy(loading = true) }
    }
}

class FeedViewModel : ViewModel() {
    val state: StateFlow<FeedState>
        field = MutableStateFlow(FeedState())

    fun refresh() {
        state.update { it.copy(loading = true) }
    }
}

fun main() {
    val vm = FeedViewModel()
    vm.refresh()
    println(vm.state.value)
}
