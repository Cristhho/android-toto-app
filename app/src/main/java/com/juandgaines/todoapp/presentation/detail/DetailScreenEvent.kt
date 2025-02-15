package com.juandgaines.todoapp.presentation.detail

sealed class DetailScreenEvent {
    data object TaskCreated: DetailScreenEvent()
}