package contexts

interface Analytics {
    fun track(event: String, vararg params: Pair<String, Any>)
}

class Cart(val total: Long)

context(analytics: Analytics)
fun checkout(cart: Cart) {
    analytics.track("checkout", "total" to cart.total)
}

fun onCheckoutClicked(analytics: Analytics, cart: Cart) =
    context(analytics) {
        checkout(cart)
    }

fun onCheckoutClickedExplicit(analytics: Analytics, cart: Cart) =
    checkout(cart, analytics = analytics)
