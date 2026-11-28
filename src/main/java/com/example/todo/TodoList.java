package com.example.todo;

import java.util.ArrayList;
import java.util.List;

public final class TodoList {
    private final List<String> tasks = new ArrayList<>();

    public void addTask(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Task description cannot be empty.");
        }
        tasks.add(description.trim());
    }

    public List<String> getTasks() {
        return List.copyOf(tasks);
    }

    public String removeTask(int taskNumber) {
        if (taskNumber < 1 || taskNumber > tasks.size()) {
            throw new IllegalArgumentException("Invalid task number.");
        }
        return tasks.remove(taskNumber - 1);
    }
}
