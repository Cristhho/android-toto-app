package com.juandgaines.todoapp.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.juandgaines.todoapp.domain.Category
import com.juandgaines.todoapp.domain.Task

@Entity(tableName = "tasks")
data class TaskEntity (
    @PrimaryKey(autoGenerate = false)
    val id: String,
    val title: String,
    val description: String?,
    @ColumnInfo(name = "is_completed")
    val isCompleted: Boolean,
    val category: String?
) {
    fun toTask(): Task {
        return Task(
            id = id,
            title = title,
            description = description,
            completed = isCompleted,
            category = Category.entries.find { it.toString() == category }
        )
    }

    companion object {
        fun fromTask(task: Task): TaskEntity {
            return TaskEntity(
                id = task.id,
                title = task.title,
                description = task.description,
                category = task.category.toString(),
                isCompleted = task.completed
            )
        }
    }
}
