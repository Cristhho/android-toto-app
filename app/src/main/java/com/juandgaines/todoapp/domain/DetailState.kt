package com.juandgaines.todoapp.domain

data class DetailState(
    val taskName: String = "",
    val taskDescription: String? = null,
    val category: Category? = null,
    val isTaskDone: Boolean = false
)
