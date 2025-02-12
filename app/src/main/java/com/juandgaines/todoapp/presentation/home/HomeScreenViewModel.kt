package com.juandgaines.todoapp.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juandgaines.todoapp.data.FakeTaskLocalDataSource
import com.juandgaines.todoapp.domain.HomeDataState
import com.juandgaines.todoapp.presentation.home.providers.completedTask
import com.juandgaines.todoapp.presentation.home.providers.pendingTask
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class HomeScreenViewModel: ViewModel() {
    private val taskLodalDataSource = FakeTaskLocalDataSource

    var state by mutableStateOf(HomeDataState())
        private set

    private val eventChannel = Channel<HomeScreenEvent>()
    val event = eventChannel.receiveAsFlow()

    init {
        state.copy(
            date = LocalDate.now().let {
                DateTimeFormatter.ofPattern("EEEE, MMMM dd yyyy").format(it)
            }
        )
        taskLodalDataSource.taskFlow
            .onEach {
                val completed = it.filter{ task -> task.completed }
                val pending = it.filter{ task -> !task.completed }

                state = state.copy(
                    summary = pending.size.toString(),
                    completedTasks = completed,
                    pendingTasks = pending
                )
            }
            .launchIn(viewModelScope)
    }

    fun onAction(action: HomeScreenAction) {
        viewModelScope.launch {
            when (action) {
                HomeScreenAction.OnDeleteAllTasks -> {
                    taskLodalDataSource.deleteAllTask()
                    eventChannel.send(HomeScreenEvent.DeletedAllTasks)
                }
                is HomeScreenAction.OnDeleteTask -> {
                    taskLodalDataSource.deleteTask(action.task)
                    eventChannel.send(HomeScreenEvent.DeletedTask)
                }
                is HomeScreenAction.OnToggleTask -> {
                    val updatedTask = action.task.copy(completed = !action.task.completed)
                    taskLodalDataSource.updateTask(updatedTask)
                }
                else -> Unit
            }
        }
    }
}