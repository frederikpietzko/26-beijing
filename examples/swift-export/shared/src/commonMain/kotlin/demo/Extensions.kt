package demo

fun String.isValidEmail(): Boolean = contains("@")

val Post.isLong: Boolean get() = title.length > 20

fun Tab.next(): Tab = Tab.entries[(ordinal + 1) % Tab.entries.size]
