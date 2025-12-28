package com.sushil.navigationthree.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {

    @Serializable
    data object ToDoList : Route, NavKey

    @Serializable
    data class ToDoDetails(val todoId: Int) : Route, NavKey
}