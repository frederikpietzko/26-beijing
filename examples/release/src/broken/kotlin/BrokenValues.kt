package broken

import values.Price

fun identity(a: Price, b: Price) = a === b

fun copy(a: Price) = a.copy(cents = 100)
