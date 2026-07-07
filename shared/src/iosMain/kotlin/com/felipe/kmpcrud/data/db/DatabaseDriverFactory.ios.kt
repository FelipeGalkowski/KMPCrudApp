package com.felipe.kmpcrud.data.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.felipe.kmpcrud.db.AppDatabase

/**
 * Implementação iOS: usa o NativeSqliteDriver do SQLDelight, que fala
 * diretamente com a SQLite nativa do iOS/macOS (via cinterop). Não depende
 * de Context nem de nenhuma classe do Android.
 *
 * Isso prova, na prática, o requisito do trabalho: a MESMA lógica de
 * negócio (TaskRepositoryImpl) e o mesmo schema (Task.sq) funcionam tanto no
 * Android quanto no iOS — só o driver de baixo nível muda.
 */
actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(AppDatabase.Schema, "tasks.db")
    }
}
