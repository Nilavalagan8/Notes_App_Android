package com.example.notes.data.dataSource
import app.cash.sqldelight.db.SqlDriver
expect class DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}