package com.todoapp;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TodoManager {
    private final List<Todo> todos = new ArrayList<>();

    public Todo addTodo(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        Todo todo = new Todo(title.trim());
        todos.add(todo);
        return todo;
    }

    public boolean completeTodo(int id) {
        Optional<Todo> found = todos.stream().filter(t -> t.getId() == id).findFirst();
        found.ifPresent(t -> t.setCompleted(true));
        return found.isPresent();
    }

    public boolean deleteTodo(int id) {
        return todos.removeIf(t -> t.getId() == id);
    }

    public List<Todo> getAllTodos() {
        return new ArrayList<>(todos);
    }

    public List<Todo> getPendingTodos() {
        return todos.stream().filter(t -> !t.isCompleted()).collect(java.util.stream.Collectors.toList());
    }

    public List<Todo> getCompletedTodos() {
        return todos.stream().filter(Todo::isCompleted).collect(java.util.stream.Collectors.toList());
    }

    public int size() {
        return todos.size();
    }
}
