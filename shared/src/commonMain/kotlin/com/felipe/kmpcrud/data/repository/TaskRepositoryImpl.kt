package com.felipe.kmpcrud.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.felipe.kmpcrud.data.db.DatabaseDriverFactory
import com.felipe.kmpcrud.db.AppDatabase
import com.felipe.kmpcrud.domain.model.Task
import com.felipe.kmpcrud.domain.repository.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import com.felipe.kmpcrud.db.Task as TaskRow

/**
 * Implementação concreta do CRUD usando SQLDelight.
 *
 * Fica também no commonMain: o SQLDelight compila as queries do Task.sq
 * para uma API Kotlin comum (queries.selectAll(), queries.insertTask() etc.),
 * então esta classe roda sem alterações em Android, iOS, Desktop... A única
 * peça específica de plataforma é o SqlDriver, injetado via DatabaseDriverFactory.
 */
class TaskRepositoryImpl(
    databaseDriverFactory: DatabaseDriverFactory
) : TaskRepository {

    private val database = AppDatabase(databaseDriverFactory.createDriver())
    private val queries = database.taskQueries

    private fun TaskRow.toDomain() = Task(
        id = id,
        title = title,
        description = description,
        isDone = isDone,
        createdAt = createdAt
    )

    override fun observeTasks(): Flow<List<Task>> =
        queries.selectAll()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { rows -> rows.map { it.toDomain() } } // db.Task -> domain.Task

    override suspend fun getById(id: Long): Task? = withContext(Dispatchers.Default) {
        queries.selectById(id).executeAsOneOrNull()?.toDomain()
    }

    override suspend fun create(title: String, description: String): Long =
        withContext(Dispatchers.Default) {
            queries.transactionWithResult {
                queries.insertTask(
                    title = title,
                    description = description,
                    isDone = false,
                    createdAt = currentTimeMillis()
                )
                queries.lastInsertRowId().executeAsOne()
            }
        }

    override suspend fun update(task: Task) = withContext(Dispatchers.Default) {
        queries.updateTask(
            title = task.title,
            description = task.description,
            isDone = task.isDone,
            id = task.id
        )
    }

    override suspend fun toggleDone(id: Long, isDone: Boolean) = withContext(Dispatchers.Default) {
        queries.toggleDone(isDone, id)
    }

    override suspend fun delete(id: Long) = withContext(Dispatchers.Default) {
        queries.deleteTask(id)
    }

    override suspend fun deleteAll() = withContext(Dispatchers.Default) {
        queries.deleteAll()
    }
}

/**
 * expect/actual simples para pegar o timestamp atual, já que
 * java.lang.System não existe em iosMain.
 */
expect fun currentTimeMillis(): Long
