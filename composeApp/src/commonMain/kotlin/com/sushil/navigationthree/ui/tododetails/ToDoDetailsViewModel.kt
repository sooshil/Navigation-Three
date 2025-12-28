package com.sushil.navigationthree.ui.tododetails

import androidx.lifecycle.ViewModel
import com.sushil.navigationthree.ui.todolist.ToDoItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ToDoDetailsViewModel(
    private val toDoId: Int
): ViewModel() {

    private val _uiState = MutableStateFlow(ToDoDetailsUiState(toDoId = toDoId))
    val uiState: StateFlow<ToDoDetailsUiState> = _uiState.asStateFlow()
}