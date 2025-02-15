package com.juandgaines.todoapp.presentation.detail.provider

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.juandgaines.todoapp.domain.Category
import com.juandgaines.todoapp.domain.DetailState

class TaskScreenStatePreviewProvider: PreviewParameterProvider<DetailState> {
    override val values: Sequence<DetailState>
        get() = sequenceOf(
            DetailState(
                taskName = TextFieldState("Task 1"),
                taskDescription = TextFieldState("Description 1"),
                isTaskDone = false,
                category = Category.WORK
            ),
            DetailState(
                taskName = TextFieldState("Task 2"),
                taskDescription = TextFieldState("Description 2"),
                isTaskDone = true,
                category = Category.WORK
            ),
            DetailState(
                taskName = TextFieldState("Task 3"),
                taskDescription = TextFieldState("Description 3"),
                isTaskDone = false,
                category = Category.OTHER
            ),
            DetailState(
                taskName = TextFieldState("Task 4"),
                taskDescription = TextFieldState("Description 4"),
                isTaskDone = true,
                category = null
            ),
            DetailState(
                taskName = TextFieldState("Task 5"),
                taskDescription = TextFieldState(),
                isTaskDone = false,
                category = null
            )
        )
}