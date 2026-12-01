package companions

import android.content.Intent

data class Price(val cents: Long, val currency: String) {
    companion {
        val Free = Price(0, "CNY")
        fun yuan(amount: Long) = Price(amount * 100, "CNY")
    }
}

data class PriceBefore(val cents: Long, val currency: String) {
    companion object {
        val Free = PriceBefore(0, "CNY")
        fun yuan(amount: Long) = PriceBefore(amount * 100, "CNY")
    }
}

companion fun Intent.share(text: String): Intent =
    Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)

fun main() {
    println(Price.Free)
    println(Price.yuan(20))
    println(Intent.share("Look at this!"))
}
