package com.sushil.navigationthree.features.tododetails

sealed class ToDoDetailsEvent {
    object OnBackPressed : ToDoDetailsEvent()
}