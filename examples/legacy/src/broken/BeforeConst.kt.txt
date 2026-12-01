package constants

annotation class Query(val value: String)

interface UserDao {
    @Query("""
        SELECT * FROM users
        WHERE active = 1
    """.trimIndent())
    fun findActive(): List<String>
}
