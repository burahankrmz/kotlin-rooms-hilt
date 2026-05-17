package com.task.kotlinrooms.data.repositories

import com.task.kotlinrooms.data.datasources.locale.TodoEntity
import kotlinx.coroutines.flow.Flow

interface TodoRepository {

    fun observeTodos(): Flow<List<TodoEntity>>

    suspend fun getTodoById(id: Long): TodoEntity?

    suspend fun insertTodo(todo: TodoEntity)

    suspend fun deleteTodo(todo: TodoEntity)

    suspend fun updateTodo(todo: TodoEntity)

    suspend fun setCompleted(
        id: Long,
        isCompleted: Boolean
    )
}