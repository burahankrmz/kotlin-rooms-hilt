package com.task.kotlinrooms.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.task.kotlinrooms.data.datasources.locale.TodoEntity
import com.task.kotlinrooms.data.repositories.TodoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val todoRepository: TodoRepository
) : ViewModel() {

    val todos: StateFlow<List<TodoEntity>> = todoRepository
        .observeTodos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun addTodo(title: String) {
        val trimmedTitle = title.trim()

        if (trimmedTitle.isEmpty()) return

        viewModelScope.launch {
            todoRepository.insertTodo(
                TodoEntity(
                    title = trimmedTitle
                )
            )
        }
    }

    fun setCompleted(
        todo: TodoEntity,
        isCompleted: Boolean
    ) {
        if (todo.isCompleted == isCompleted) return

        viewModelScope.launch {
            todoRepository.setCompleted(
                id = todo.id,
                isCompleted = isCompleted
            )
        }
    }

    fun deleteTodo(todo: TodoEntity) {
        viewModelScope.launch {
            todoRepository.deleteTodo(todo)
        }
    }
}