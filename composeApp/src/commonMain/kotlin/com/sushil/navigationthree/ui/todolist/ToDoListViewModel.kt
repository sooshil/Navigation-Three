package com.sushil.navigationthree.ui.todolist

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

/**
 * A ViewModel for the To-Do list screen.
 * In a real KMP application, you would use a multiplatform ViewModel library
 * like moko-mvvm or build your own expect/actual implementation.
 * For simplicity, this is a plain class.
 */
class ToDoListViewModel {

    private val _uiState = MutableStateFlow(ToDoListUiState())
    val uiState: StateFlow<ToDoListUiState> = _uiState.asStateFlow()

    init {
        // Initialize with some sample data
        _uiState.value = ToDoListUiState(
            toDoList = (1..30).map {
                ToDoItem(it, "To-Do #$it", Random.nextBoolean())
            }
        )
    }

    fun onEvent(event: ToDoListEvent) {
        when (event) {
            is ToDoListEvent.AddToDo -> {
                val newToDo = ToDoItem(
                    // Using random for simplicity, a real app would use a better ID generation
                    id = Random.nextInt(),
                    title = event.title,
                    isCompleted = false
                )
                _uiState.update { currentState ->
                    currentState.copy(
                        toDoList = currentState.toDoList + newToDo
                    )
                }
            }
            is ToDoListEvent.DeleteToDo -> {
                _uiState.update { currentState ->
                    currentState.copy(
                        toDoList = currentState.toDoList.filterNot { it.id == event.toDoItem.id }
                    )
                }
            }
            is ToDoListEvent.ToggleToDoCompletion -> {
                _uiState.update { currentState ->
                    val updatedList = currentState.toDoList.map {
                        if (it.id == event.toDoItem.id) {
                            it.copy(isCompleted = !it.isCompleted)
                        } else {
                            it
                        }
                    }
                    currentState.copy(toDoList = updatedList)
                }
            }

            else -> {}
        }
    }
}