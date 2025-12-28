package com.sushil.navigationthree.ui.tododetails

import com.sushil.navigationthree.ui.todolist.ToDoItem

data class ToDoDetailsUiState(
    val isLoading: Boolean = true,
    val toDoId: Int
)