package com.felipe.kmpcrud.data.db

import app.cash.sqldelight.db.SqlDriver

/**
 * Ponto de variação entre plataformas (expect/actual).
 *
 * O SQLDelight gera código Kotlin comum a partir do Task.sq, mas o driver
 * que efetivamente abre o arquivo .db no disco é diferente em cada
 * plataforma (Android usa SQLiteOpenHelper, iOS usa a SQLite nativa do
 * sistema). Por isso essa classe é "expect" aqui no commonMain e tem uma
 * implementação "actual" dentro de androidMain e outra dentro de iosMain.
 *
 * É isso que garante que TODO o resto (Repository, regras de negócio,
 * queries) seja 100% agnóstico de plataforma.
 */
expect class DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}
