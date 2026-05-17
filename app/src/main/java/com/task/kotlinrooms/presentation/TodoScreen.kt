package com.task.kotlinrooms.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.task.kotlinrooms.R
import com.task.kotlinrooms.data.datasources.locale.TodoEntity

@Composable
fun TodoRoute(
    viewModel: TodoViewModel
) {
    val todos by viewModel.todos.collectAsStateWithLifecycle()

    TodoScreen(
        todos = todos,
        onAddTodo = viewModel::addTodo,
        onCompletedChange = viewModel::setCompleted,
        onDeleteTodo = viewModel::deleteTodo
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(
    todos: List<TodoEntity>,
    onAddTodo: (String) -> Unit,
    onCompletedChange: (TodoEntity, Boolean) -> Unit,
    onDeleteTodo: (TodoEntity) -> Unit
) {
    var title by rememberSaveable {
        mutableStateOf("")
    }

    fun submitTodo() {
        val value = title.trim()

        if (value.isNotEmpty()) {
            onAddTodo(value)
            title = ""
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.todo_list_title))
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            AddTodoSection(
                title = title,
                onTitleChange = { title = it },
                onSubmit = ::submitTodo
            )

            if (todos.isEmpty()) {
                EmptyTodoContent(
                    modifier = Modifier
                        .fillMaxSize()
                )
            } else {
                TodoList(
                    todos = todos,
                    onCompletedChange = onCompletedChange,
                    onDeleteTodo = onDeleteTodo
                )
            }
        }
    }
}

@Composable
private fun AddTodoSection(
    title: String,
    onTitleChange: (String) -> Unit,
    onSubmit: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = title,
            onValueChange = onTitleChange,
            label = {
                Text(text = "Todo")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    onSubmit()
                }
            )
        )

        Spacer(modifier = Modifier.width(8.dp))

        Button(
            onClick = onSubmit
        ) {
            Text(text = stringResource(R.string.add_todo))
        }
    }
}

@Composable
private fun TodoList(
    todos: List<TodoEntity>,
    onCompletedChange: (TodoEntity, Boolean) -> Unit,
    onDeleteTodo: (TodoEntity) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = todos,
            key = { todo -> todo.id }
        ) { todo ->
            TodoItem(
                todo = todo,
                onCompletedChange = { isCompleted ->
                    onCompletedChange(todo, isCompleted)
                },
                onDeleteClick = {
                    onDeleteTodo(todo)
                }
            )
        }
    }
}

@Composable
private fun TodoItem(
    todo: TodoEntity,
    onCompletedChange: (Boolean) -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 12.dp,
                    vertical = 8.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = onCompletedChange
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    text = todo.title,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (todo.isCompleted) {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    }
                )

                todo.description
                    ?.takeIf { it.isNotBlank() }
                    ?.let { description ->
                        Text(
                            text = description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
            }

            TextButton(
                onClick = onDeleteClick
            ) {
                Text(text = stringResource(R.string.delete_todo))
            }
        }
    }
}

@Composable
private fun EmptyTodoContent(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.empty_todo_title),
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = stringResource(R.string.empty_todo_description),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}