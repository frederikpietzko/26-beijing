package destructuring

data class User(val username: String, val email: String)

val user = User("alice", "alice@example.com")

fun positional() {
    val (email, username) = user
    println(email)
}

fun nameBased() {
    (val email, val username) = user
    println(email)
}

fun renamed() {
    (val mail = email, val name = username) = user
    println(mail)
}

fun brackets() {
    val [username, email] = user
    println(email)
}

fun main() {
    positional()
    nameBased()
    renamed()
    brackets()
}
