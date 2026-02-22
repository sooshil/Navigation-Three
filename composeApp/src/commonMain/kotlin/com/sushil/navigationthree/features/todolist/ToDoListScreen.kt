package com.sushil.navigationthree.features.todolist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import navigationthree.composeapp.generated.resources.Res
import navigationthree.composeapp.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource

@Composable
fun ToDoListScreenRoot(
    onToDoClick: (Int) -> Unit
) {
    // for KMM project, calling just viewmodel() doesn't work and the
    // corresponding viewmodel needs to be explicitly initialized as per this video.
    // else android works fine, however iOS crashes.
    // https://youtu.be/G_e9XL5tI6U?si=Bj5wHNz03VvuBCGF&t=2315
    val viewModel: ToDoListViewModel = viewModel {
        ToDoListViewModel()
    }
    val uiState by viewModel.uiState.collectAsState()

    ToDoListScreen(
        uiState = uiState,
        onEvent = {
            if (it is ToDoListEvent.OnToDoClick) {
                onToDoClick(it.toDoItem.id)
            } else viewModel.onEvent(it)
        }
    )
}

@Composable
fun ToDoListScreen(
    modifier: Modifier = Modifier,
    uiState: ToDoListUiState = ToDoListUiState(),
    onEvent: (ToDoListEvent) -> Unit = {}
) {
    var newToDo by remember { mutableStateOf("") }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextField(
                    value = newToDo,
                    onValueChange = { newToDo = it },
                    label = { Text("New To-Do") },
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = {
                        if (newToDo.isNotBlank()) {
                            onEvent(ToDoListEvent.AddToDo(newToDo))
                            newToDo = ""
                        }
                    }
                ) {
                    Text("Add")
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.toDos) { toDoItem ->
                    ToDoListItem(
                        item = toDoItem,
                        onItemClick = { onEvent(ToDoListEvent.OnToDoClick(toDoItem)) },
                        onCompletionToggle = { onEvent(ToDoListEvent.ToggleToDoCompletion(toDoItem)) },
                        onDelete = { onEvent(ToDoListEvent.DeleteToDo(toDoItem)) }
                    )
                }
            }
        }
    }
}

@Composable
fun ToDoListItem(
    item: ToDoItem,
    onItemClick: () -> Unit,
    onCompletionToggle: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = item.isCompleted,
                onCheckedChange = { onCompletionToggle() }
            )
            Text(
                text = item.title,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        IconButton(onClick = onDelete) {
            Icon(
                painter = painterResource(Res.drawable.compose_multiplatform),
                contentDescription = "Delete To-Do"
            )
        }
    }
}