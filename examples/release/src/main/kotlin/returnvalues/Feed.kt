@file:MustUseReturnValues

package returnvalues

data class FeedState(
    val items: List<String> = emptyList(),
    val loading: Boolean = false,
)

fun onRefresh(state: FeedState): FeedState {
    state.copy(loading = true)
    return state
}
