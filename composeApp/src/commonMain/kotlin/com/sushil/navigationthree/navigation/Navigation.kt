package com.sushil.navigationthree.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.sushil.navigationthree.features.tododetails.ToDoDetailsScreenRoot
import com.sushil.navigationthree.features.todolist.ToDoListScreenRoot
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
        entryProvider = entryProvider {
            entry<Route.ToDoList> {
                ToDoListScreenRoot(
                    onToDoClick = {
                        backStack.add(Route.ToDoDetails(it))
                    }
                )
            }
            entry<Route.ToDoDetails> {
                ToDoDetailsScreenRoot(
                    toDoId = it.todoId,
                    onBack = {
                        backStack.remove(it)
                    }
                )
            }
        }
    )
}