package com.sushil.navigationthree.features.todolist

data class ToDoListUiState(
    val toDos: List<ToDoItem> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)