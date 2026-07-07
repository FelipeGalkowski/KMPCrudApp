package com.felipe.kmpcrud.data.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.felipe.kmpcrud.db.AppDatabase

/**
 * Implementação Android: usa o AndroidSqliteDriver, que por baixo dos panos
 * usa o SQLiteOpenHelper padrão do Android. O Context precisa ser injetado
 * (vem da Application do app Android).
 */
actual class DatabaseDriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            schema = AppDatabase.Schema,
            context = context,
            name = "tasks.db"
        )
    }
}
