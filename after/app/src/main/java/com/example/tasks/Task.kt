package com.example.tasks

data class Task(
    val id: Int,
    val title: String,
    val isDone: Boolean,
    val dueDate: String?,
)
