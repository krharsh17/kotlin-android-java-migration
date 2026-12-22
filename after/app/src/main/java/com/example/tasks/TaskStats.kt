package com.example.tasks

object TaskStats {
    @JvmStatic
    fun openCount(tasks: List<Task>): Int = tasks.count { !it.isDone }
}
