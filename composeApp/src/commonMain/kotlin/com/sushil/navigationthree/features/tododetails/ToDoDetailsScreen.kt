package com.sushil.navigationthree.features.tododetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ToDoDetailsScreenRoot(
    toDoId: Int,
    onBack: () -> Unit
) {
    // if we need to use toDoId inside the viewmodel, then we can use this way, passing the id
    // as constructor parameter in the viewmodel. however, we are not using it in this simple
    // example.

    val viewModel: ToDoDetailsViewModel = viewModel {
        ToDoDetailsViewModel(toDoId)
    }
    val uiState by viewModel.uiState.collectAsState()

    ToDoDetailsScreen(
        toDoId = toDoId,
        onEvent = { event ->
            when (event) {
                ToDoDetailsEvent.OnBackPressed -> onBack()
            }
        }
    )
}

@Composable
fun ToDoDetailsScreen(
    toDoId: Int,
    onEvent: (ToDoDetailsEvent) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = CenterHorizontally
    ) {
        Text("Details for To-Do: $toDoId")
        Button(
            onClick = { onEvent(ToDoDetailsEvent.OnBackPressed) }
        ) {
            Text("Go Back")
        }
    }
}