package com.felipe.kmpcrud.domain.model

/**
 * Modelo de domínio da aplicação.
 *
 * Fica no shared/commonMain, ou seja, é o MESMO modelo usado por Android, iOS
 * ou qualquer outra plataforma que consuma o módulo shared. Não conhece nada
 * sobre banco de dados (SQLDelight) nem sobre UI (Compose/SwiftUI) — só
 * representa o conceito de negócio "Tarefa".
 */
data class Task(
    val id: Long = 0,
    val title: String,
    val description: String,
    val isDone: Boolean = false,
    val createdAt: Long
)
