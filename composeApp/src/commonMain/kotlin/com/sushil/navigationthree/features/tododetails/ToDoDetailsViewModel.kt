package com.sushil.navigationthree.features.tododetails

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ToDoDetailsViewModel(
    private val toDoId: Int
): ViewModel() {

    init {
        println("ToDoDetailsViewModel initialized with toDoId: $toDoId")
    }

    override fun onCleared() {
        super.onCleared()
        println("ToDoDetailsViewModel cleared with toDoId: $toDoId")
    }

    private val _uiState = MutableStateFlow(ToDoDetailsUiState(toDoId = toDoId))
    val uiState: StateFlow<ToDoDetailsUiState> = _uiState.asStateFlow()
}