package com.felipe.kmpcrud.domain.repository

import com.felipe.kmpcrud.domain.model.Task
import kotlinx.coroutines.flow.Flow

/**
 * Contrato do CRUD, independente de framework de persistência.
 *
 * A camada de apresentação (Compose/Android, SwiftUI/iOS) depende SOMENTE
 * desta interface — nunca da implementação concreta com SQLDelight. Isso é
 * o núcleo da Clean Architecture aplicada aqui: se um dia trocarmos
 * SQLDelight por Room Multiplatform, só a classe TaskRepositoryImpl muda.
 */
interface TaskRepository {

    // READ (observável — a UI recompõe automaticamente quando os dados mudam)
    fun observeTasks(): Flow<List<Task>>

    suspend fun getById(id: Long): Task?

    // CREATE
    suspend fun create(title: String, description: String): Long

    // UPDATE
    suspend fun update(task: Task)

    suspend fun toggleDone(id: Long, isDone: Boolean)

    // DELETE
    suspend fun delete(id: Long)

    suspend fun deleteAll()
}
