package literals

enum class Role { ADMIN, USER }

fun grant(user: String, roles: Set<Role>) = println("$user: $roles")

class Route(val segments: List<String>) {
    companion object {
        operator fun of(vararg segments: String) = Route(segments.toList())
    }
}

fun main() {
    val ids = [1, 2, 3]
    val tags: MutableList<String> = []
    grant("alice", [Role.ADMIN, Role.USER])
    val deepLink: Route = ["app", "feed", "42"]
    println(ids)
    println(tags)
    println(deepLink.segments)
}
