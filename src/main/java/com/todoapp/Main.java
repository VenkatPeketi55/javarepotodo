package com.todoapp;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final TodoManager manager = new TodoManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════╗");
        System.out.println("║      Java To-Do App      ║");
        System.out.println("╚══════════════════════════╝");

        // Seed some sample tasks
        manager.addTodo("Learn Java basics");
        manager.addTodo("Build a CLI project");
        manager.addTodo("Push code to GitHub");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> listTodos();
                case "2" -> addTodo();
                case "3" -> completeTodo();
                case "4" -> deleteTodo();
                case "5" -> {
                    System.out.println("Goodbye! 👋");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. List all todos");
        System.out.println("2. Add a todo");
        System.out.println("3. Mark todo as complete");
        System.out.println("4. Delete a todo");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static void listTodos() {
        List<Todo> todos = manager.getAllTodos();
        if (todos.isEmpty()) {
            System.out.println("\n No todos yet. Add one!");
        } else {
            System.out.println("\n--- Your Todos (" + todos.size() + ") ---");
            todos.forEach(System.out::println);
        }
    }

    private static void addTodo() {
        System.out.print("Enter todo title: ");
        String title = scanner.nextLine();
        try {
            Todo todo = manager.addTodo(title);
            System.out.println("✅ Added: " + todo);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void completeTodo() {
        System.out.print("Enter todo ID to mark complete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            if (manager.completeTodo(id)) {
                System.out.println("✅ Todo #" + id + " marked as complete!");
            } else {
                System.out.println("❌ Todo #" + id + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter a valid number.");
        }
    }

    private static void deleteTodo() {
        System.out.print("Enter todo ID to delete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            if (manager.deleteTodo(id)) {
                System.out.println("🗑️  Todo #" + id + " deleted.");
            } else {
                System.out.println("❌ Todo #" + id + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter a valid number.");
        }
    }
}
