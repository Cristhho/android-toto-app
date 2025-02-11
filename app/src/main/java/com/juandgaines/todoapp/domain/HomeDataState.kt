package com.juandgaines.todoapp.domain

data class HomeDataState(
    val date: String = "",
    val summary: String = "",
    val completedTasks: List<Task> = emptyList(),
    val pendingTasks: List<Task> = emptyList()
)
