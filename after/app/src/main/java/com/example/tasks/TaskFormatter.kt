@file:JvmName("TaskFormatter")

package com.example.tasks

fun Task.summary(): String {
    val mark = if (isDone) "[x] " else "[ ] "
    val due = dueDate?.takeIf { it.isNotEmpty() }?.let { " (due $it)" }.orEmpty()
    return mark + title + due
}
