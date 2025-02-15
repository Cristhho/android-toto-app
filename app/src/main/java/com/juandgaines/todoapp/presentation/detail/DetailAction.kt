package com.juandgaines.todoapp.presentation.detail

import com.juandgaines.todoapp.domain.Category

interface DetailAction {
    data object SaveTask: DetailAction
    data object Back: DetailAction
    data class ChangeTaskCategory(val category: Category): DetailAction
    data class ChangeTaskDone(val isTaskDone: Boolean): DetailAction
}