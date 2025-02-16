package com.juandgaines.todoapp.domain

import androidx.compose.foundation.text.input.TextFieldState

data class DetailState(
    val taskName: TextFieldState = TextFieldState(),
    val taskDescription: TextFieldState = TextFieldState(),
    val category: Category? = null,
    val isTaskDone: Boolean = false,
    val canSaveTask: Boolean = false
)
