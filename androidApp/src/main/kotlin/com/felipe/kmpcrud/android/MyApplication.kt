package com.felipe.kmpcrud.android

import android.app.Application
import com.felipe.kmpcrud.data.db.DatabaseDriverFactory
import com.felipe.kmpcrud.data.repository.TaskRepositoryImpl
import com.felipe.kmpcrud.domain.repository.TaskRepository

/**
 * Ponto único onde o app Android "liga" a peça específica de plataforma
 * (Context -> DatabaseDriverFactory) com a lógica de negócio 100% agnóstica
 * que vive no shared module (TaskRepositoryImpl).
 *
 * Isso é uma injeção de dependência manual, simples de propósito para não
 * adicionar mais uma biblioteca (Koin/Hilt) e manter o foco no requisito do
 * trabalho: o CRUD e a persistência local no shared module.
 */
class MyApplication : Application() {

    lateinit var taskRepository: TaskRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val driverFactory = DatabaseDriverFactory(applicationContext)
        taskRepository = TaskRepositoryImpl(driverFactory)
    }
}
