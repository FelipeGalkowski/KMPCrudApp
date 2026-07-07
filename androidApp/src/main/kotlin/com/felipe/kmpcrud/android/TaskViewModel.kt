package com.felipe.kmpcrud.android

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.felipe.kmpcrud.domain.model.Task
import com.felipe.kmpcrud.domain.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel do Android (camada de apresentação). NÃO contém regra de
 * negócio nem SQL: apenas expõe o estado da tela e delega toda operação
 * de CRUD para o TaskRepository vindo do shared module.
 */
class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    val tasks: StateFlow<List<Task>> = repository.observeTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun create(title: String, description: String) {
        if (title.isBlank()) return
        viewModelScope.launch { repository.create(title, description) }
    }

    fun update(task: Task) {
        viewModelScope.launch { repository.update(task) }
    }

    fun toggleDone(task: Task) {
        viewModelScope.launch { repository.toggleDone(task.id, !task.isDone) }
    }

    fun delete(task: Task) {
        viewModelScope.launch { repository.delete(task.id) }
    }
}

class TaskViewModelFactory(
    private val repository: TaskRepository
) : androidx.lifecycle.ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TaskViewModel(repository) as T
    }
}
