package com.juandgaines.todoapp.domain

data class Task(
    val id: String,
    val title: String,
    val description: String?,
    val completed: Boolean = false,
    val category: Category? = null
)
