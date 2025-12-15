package com.ilya.todoapp.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ilya.todoapp.data.model.Task
import com.ilya.todoapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class TasksViewModel(
    private val taskRepository: TaskRepository
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks = _tasks.asStateFlow()

    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    init {
        taskRepository.getAllTasks().onEach { tasks ->
            _tasks.value = tasks.sortedWith(
                compareBy<Task> { it.isCompleted }
                    .thenBy { it.deadline ?: Long.MAX_VALUE }
            )
        }.launchIn(viewModelScope)
    }

    fun addTask(title: String, description: String, deadline: Long?) {
        val task = Task(title = title, description = description, deadline = deadline)
        viewModelScope.launch {
            taskRepository.insertTask(task)
        }
    }

    fun updateTask(task: Task, title: String, description: String, deadline: Long?) {
        val updatedTask = task.copy(title = title, description = description, deadline = deadline)
        viewModelScope.launch {
            taskRepository.updateTask(updatedTask)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskRepository.deleteTask(task)
        }
    }

    fun toggleTaskCompletion(task: Task) {
        val updatedTask = task.copy(isCompleted = !task.isCompleted)
        viewModelScope.launch {
            taskRepository.updateTask(updatedTask)
        }
    }

    fun selectTask(task: Task?) {
        _uiState.value = _uiState.value.copy(selectedTask = task)
    }

    fun showAddTaskDialog() {
        _uiState.value = _uiState.value.copy(showAddDialog = true)
    }

    fun hideAddTaskDialog() {
        _uiState.value = _uiState.value.copy(showAddDialog = false)
    }
}

data class UiState(
    val showAddDialog: Boolean = false,
    val selectedTask: Task? = null
)
