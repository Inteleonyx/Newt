package com.inteleonyx.newt.database

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import java.sql.SQLException

class NewtDatabase(
    dbUrl: String,
    dbPort: Int,
    dbName: String,
    dbUser: String,
    dbPassword: String,
) {
    private val dataSource: HikariDataSource? = null

    init {
        try {
            Class.forName("com.mysql.jdbc.Driver")
        } catch (e: ClassNotFoundException) {
            e.printStackTrace()
        }
        try {
            val config = HikariConfig()
            config.jdbcUrl = "jdbc:mariadb://$dbUrl:$dbPort/$dbName"
            config.username = dbUser
            config.password = dbPassword
            val dataSource = HikariDataSource(config)
        } catch(e: Exception) {
            e.printStackTrace()
        }
    }

    fun createUser(id: Long, name: String) {
        val sql = """create table users(
                id: int
            )""".trimIndent()
        try {
            dataSource?.connection.use { connection ->
                connection?.prepareStatement(sql).use { preparedStatement ->
                    preparedStatement?.executeUpdate()
                }
            }
        } catch (e: SQLException) {
            e.printStackTrace()
        }
    }

    fun databaseSearch(id: Long) {
        val sql = """

        """.trimIndent()
        try {
            dataSource?.connection.use { connection ->
                connection?.prepareStatement(sql).use { preparedStatement ->
                    preparedStatement?.executeQuery()
                }
            }
        }
    }

    fun close() {
        dataSource?.close()
    }
}