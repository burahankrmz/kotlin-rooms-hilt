package com.task.kotlinrooms.data.repositories

import com.task.kotlinrooms.data.datasources.locale.TodoDao
import com.task.kotlinrooms.data.datasources.locale.TodoEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TodoRepositoryImpl @Inject constructor(
    private val todoDao: TodoDao
) : TodoRepository {

    override fun observeTodos(): Flow<List<TodoEntity>> {
        return todoDao.observeTodos()
    }

    override suspend fun getTodoById(id: Long): TodoEntity? {
        return todoDao.getTodoById(id)
    }

    override suspend fun insertTodo(todo: TodoEntity) {
        return todoDao.addTodo(todo)
    }

    override suspend fun deleteTodo(todo: TodoEntity) {
        todoDao.deleteTodo(todo)
    }

    override suspend fun updateTodo(todo: TodoEntity) {
        todoDao.updateTodo(todo)
    }

    override suspend fun setCompleted(
        id: Long,
        isCompleted: Boolean
    ) {
        todoDao.setCompleted(
            id = id,
            isCompleted = isCompleted
        )
    }
}