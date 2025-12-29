package com.sushil.navigationthree.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.sushil.navigationthree.ui.tododetails.ToDoDetailsScreenRoot
import com.sushil.navigationthree.ui.todolist.ToDoListScreenRoot
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Composable
fun Navigation() {

    val backStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Route.ToDoList::class, Route.ToDoList.serializer())
                    subclass(Route.ToDoDetails::class, Route.ToDoDetails.serializer())
                }
            }
        },
        Route.ToDoList
    )
    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = { key ->
            when (key) {
                is Route.ToDoList -> {
                    NavEntry(key) {
                        ToDoListScreenRoot(
                            onToDoClick = {
                                backStack.add(Route.ToDoDetails(it))
                            }
                        )
                    }
                }
                is Route.ToDoDetails -> {
                    NavEntry(key) {
                        ToDoDetailsScreenRoot(
                            toDoId = key.todoId,
                            onBack = {
                                backStack.remove(it)
                            }
                        )
                    }
                }
                else -> error("Unknown NavKey: $key")
            }
        }
    )
}