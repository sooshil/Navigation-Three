package com.sushil.navigationthree.ui.tododetails

sealed class ToDoDetailsEvent {
    object OnBackPressed : ToDoDetailsEvent()
}