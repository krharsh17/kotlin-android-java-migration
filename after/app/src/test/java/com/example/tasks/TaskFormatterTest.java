package com.example.tasks;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TaskFormatterTest {

    @Test
    public void summaryShowsDueDateAndState() {
        Task task = new Task(2, "Run the app", false, "Friday");
        assertEquals("[ ] Run the app (due Friday)", TaskFormatter.summary(task));
    }

    @Test
    public void summaryOmitsMissingDueDate() {
        Task task = new Task(1, "Install", true, null);
        assertEquals("[x] Install", TaskFormatter.summary(task));
    }
}
