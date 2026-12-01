package values

value class Price(val cents: Long, val currency: String)

data class Item(val title: String)

sealed interface LoadState
value class Loaded(val items: List<Item>) : LoadState
value object Loading : LoadState

fun describe(state: LoadState): String = when (state) {
    is Loaded -> "loaded: ${state.items.size}"
    Loading -> "loading"
}

fun main() {
    val a = Price(1999, "CNY")
    val b = Price(1999, "CNY")
    println(a == b)
    println(a)
    println(describe(Loading))
    println(describe(Loaded(listOf(Item("hello")))))
}
