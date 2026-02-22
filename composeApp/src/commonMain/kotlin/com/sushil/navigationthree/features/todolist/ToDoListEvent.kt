package com.sushil.navigationthree.features.todolist

sealed class ToDoListEvent {
    data class AddToDo(val title: String) : ToDoListEvent()
    data class ToggleToDoCompletion(val toDoItem: ToDoItem) : ToDoListEvent()
    data class DeleteToDo(val toDoItem: ToDoItem) : ToDoListEvent()
    data class OnToDoClick(val toDoItem: ToDoItem) : ToDoListEvent()
}