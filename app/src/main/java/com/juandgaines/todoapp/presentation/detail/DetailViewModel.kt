package com.juandgaines.todoapp.presentation.detail

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.juandgaines.todoapp.domain.DetailState
import com.juandgaines.todoapp.domain.Task
import com.juandgaines.todoapp.domain.TaskLocalDataSource
import com.juandgaines.todoapp.presentation.navigation.DetailDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val taskLocalDataSource: TaskLocalDataSource
): ViewModel() {
    val taskData = savedStateHandle.toRoute<DetailDestination>()

    var state by mutableStateOf(DetailState())
        private set

    private val eventChannel = Channel<DetailScreenEvent>()
    val event = eventChannel.receiveAsFlow()
    private val canSaveTask = snapshotFlow { state.taskName.text.toString() }
    private var editedTask: Task? = null

    init {
        taskData.taskId?.let {
            viewModelScope.launch {
                val task = taskLocalDataSource.getTaskById(it)
                editedTask = task
                state = state.copy(
                    taskName = TextFieldState(task?.title?: ""),
                    taskDescription = TextFieldState(task?.description?: ""),
                    isTaskDone = task?.completed?: false,
                    category = task?.category
                )
            }
        }
        canSaveTask.onEach {
            state = state.copy(canSaveTask = it.isNotEmpty())
        }.launchIn(viewModelScope)
    }

    fun onAction(action: DetailAction) {
        viewModelScope.launch {
            when (action) {
                is DetailAction.ChangeTaskCategory -> {
                    state = state.copy(
                        category = action.category
                    )
                }
                is DetailAction.ChangeTaskDone -> {
                    state = state.copy(
                        isTaskDone = action.isTaskDone
                    )
                }
                DetailAction.SaveTask -> {
                    editedTask?.let {
                        taskLocalDataSource.updateTask(
                            task = it.copy(
                                id = it.id,
                                title = state.taskName.text.toString(),
                                description = state.taskDescription.text.toString(),
                                completed = state.isTaskDone,
                                category = state.category
                            )
                        )
                    }?: run {
                        val task = Task(
                            id = UUID.randomUUID().toString(),
                            title = state.taskName.text.toString(),
                            description = state.taskDescription.text.toString(),
                            completed = state.isTaskDone,
                            category = state.category
                        )
                        taskLocalDataSource.addTask(task)
                    }
                    eventChannel.send(DetailScreenEvent.TaskCreated)
                }
                else -> Unit
            }
        }
    }
}