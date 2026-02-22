package com.sushil.navigationthree.features.todolist

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

class ToDoListViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ToDoListUiState())
    val uiState: StateFlow<ToDoListUiState> = _uiState.asStateFlow()

    init {
        println("ToDoListViewModel initialized")
        _uiState.value = ToDoListUiState(
            toDos = (1..10).map {
                ToDoItem(it, "To-Do #$it", Random.nextBoolean())
            }
        )
    }

    override fun onCleared() {
        super.onCleared()
        println("ToDoListViewModel cleared")
    }

    fun onEvent(event: ToDoListEvent) {
        when (event) {
            is ToDoListEvent.AddToDo -> {
                val newToDo = ToDoItem(
                    id = Random.nextInt(),
                    title = event.title,
                    isCompleted = false
                )
                _uiState.update { currentState ->
                    currentState.copy(
                        toDos = currentState.toDos + newToDo
                    )
                }
            }

            is ToDoListEvent.DeleteToDo -> {
                _uiState.update { currentState ->
                    currentState.copy(
                        toDos = currentState.toDos.filterNot { it.id == event.toDoItem.id }
                    )
                }
            }

            is ToDoListEvent.ToggleToDoCompletion -> {
                _uiState.update { currentState ->
                    val updatedList = currentState.toDos.map {
                        if (it.id == event.toDoItem.id) {
                            it.copy(isCompleted = !it.isCompleted)
                        } else {
                            it
                        }
                    }
                    currentState.copy(toDos = updatedList)
                }
            }

            else -> {}
        }
    }
}