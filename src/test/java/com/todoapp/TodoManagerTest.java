package com.todoapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TodoManagerTest {
    private TodoManager manager;

    @BeforeEach
    void setUp() {
        manager = new TodoManager();
    }

    @Test
    void testAddTodo() {
        Todo todo = manager.addTodo("Buy groceries");
        assertNotNull(todo);
        assertEquals("Buy groceries", todo.getTitle());
        assertFalse(todo.isCompleted());
        assertEquals(1, manager.size());
    }

    @Test
    void testAddEmptyTodoThrows() {
        assertThrows(IllegalArgumentException.class, () -> manager.addTodo(""));
        assertThrows(IllegalArgumentException.class, () -> manager.addTodo("   "));
        assertThrows(IllegalArgumentException.class, () -> manager.addTodo(null));
    }

    @Test
    void testCompleteTodo() {
        Todo todo = manager.addTodo("Read a book");
        boolean result = manager.completeTodo(todo.getId());
        assertTrue(result);
        assertTrue(todo.isCompleted());
    }

    @Test
    void testCompleteNonExistentTodo() {
        boolean result = manager.completeTodo(999);
        assertFalse(result);
    }

    @Test
    void testDeleteTodo() {
        Todo todo = manager.addTodo("Clean house");
        boolean deleted = manager.deleteTodo(todo.getId());
        assertTrue(deleted);
        assertEquals(0, manager.size());
    }

    @Test
    void testGetPendingAndCompleted() {
        manager.addTodo("Task 1");
        Todo t2 = manager.addTodo("Task 2");
        manager.addTodo("Task 3");
        manager.completeTodo(t2.getId());

        List<Todo> pending = manager.getPendingTodos();
        List<Todo> completed = manager.getCompletedTodos();

        assertEquals(2, pending.size());
        assertEquals(1, completed.size());
    }
}
