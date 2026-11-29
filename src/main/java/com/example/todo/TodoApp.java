######################

package com.example.todo;

import java.util.List;
import java.util.Scanner;

public final class TodoApp {
    private TodoApp() {
    }

    public static void main(String[] args) {
        TodoList tasks = new TodoList();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== Simple Java To-Do App ===");
            boolean running = true;

            while (running && scanner.hasNextLine()) {
                printMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        addTask(scanner, tasks);
                        break;
                    case "2":
                        printTasks(tasks.getTasks());
                        break;
                    case "3":
                        removeTask(scanner, tasks);
                        break;
                    case "4":
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nChoose an option:");
        System.out.println("1. Add a task");
        System.out.println("2. View tasks");
        System.out.println("3. Remove a task");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addTask(Scanner scanner, TodoList tasks) {
        System.out.print("Enter task description: ");
        if (!scanner.hasNextLine()) {
            return;
        }

        try {
            tasks.addTask(scanner.nextLine());
            System.out.println("Task added!");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void printTasks(List<String> tasks) {
        System.out.println("\n--- Your Tasks ---");
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void removeTask(Scanner scanner, TodoList tasks) {
        System.out.print("Enter task number to remove: ");
        if (!scanner.hasNextLine()) {
            return;
        }

        try {
            int taskNumber = Integer.parseInt(scanner.nextLine().trim());
            System.out.println("Removed: " + tasks.removeTask(taskNumber));
        } catch (NumberFormatException exception) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
