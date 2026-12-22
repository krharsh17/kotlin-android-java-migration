package com.example.tasks;

public class TaskFormatter {

    public static String summary(Task task) {
        String mark = task.isDone() ? "[x] " : "[ ] ";
        if (task.getDueDate() == null || task.getDueDate().isEmpty()) {
            return mark + task.getTitle();
        }
        return mark + task.getTitle() + " (due " + task.getDueDate() + ")";
    }
}
