package com.juandgaines.todoapp.presentation.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juandgaines.todoapp.data.FakeTaskLocalDataSource
import com.juandgaines.todoapp.domain.DetailState
import com.juandgaines.todoapp.domain.Task
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.util.UUID

class DetailViewModel: ViewModel() {
    private val taskLodalDataSource = FakeTaskLocalDataSource

    var state by mutableStateOf(DetailState())
        private set

    private val eventChannel = Channel<DetailScreenEvent>()
    val event = eventChannel.receiveAsFlow()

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
                    val task = Task(
                        id = UUID.randomUUID().toString(),
                        title = state.taskName.text.toString(),
                        description = state.taskDescription.text.toString(),
                        completed = state.isTaskDone,
                        category = state.category
                    )
                    taskLodalDataSource.addTask(task)
                    eventChannel.send(DetailScreenEvent.TaskCreated)
                }
                else -> Unit
            }
        }
    }
}