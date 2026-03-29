package com.demo.spring.services;

import com.demo.spring.entity.Todo;
import com.demo.spring.exceptions.TodoNotFoundException;
import com.demo.spring.exceptions.TodoResourceException;
import com.demo.spring.repositories.TodoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private static final Logger log = LoggerFactory.getLogger(TodoService.class);

    @Autowired
    private TodoRepository todoRepository;

    public List<Todo> getAllTodos() {
        log.info("Fetching all todos");
        return todoRepository.findAll();
    }

    public Todo getTodoById(Long id) {
        log.info("Fetching todo with id: {}", id);
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    public Todo createTodo(Todo todo) {
        log.info("Creating new todo with title: {}", todo.getTitle());
        try {
            return todoRepository.save(todo);
        } catch (Exception e) {
            log.error("Failed to create todo: {}", e.getMessage());
            throw new TodoResourceException("Failed to save todo: " + e.getMessage(), e);
        }
    }

    public Todo updateTodoStatus(Long id) {
        log.info("Toggling completed status for todo id: {}", id);
        Todo todo = getTodoById(id);
        todo.setCompleted(!todo.isCompleted());
        return todoRepository.save(todo);
    }

    public Todo markImportant(Long id) {
        log.info("Toggling important status for todo id: {}", id);
        Todo todo = getTodoById(id);
        todo.setImportant(!todo.isImportant());
        return todoRepository.save(todo);
    }

    public void deleteTodo(Long id) {
        log.info("Deleting todo with id: {}", id);
        Todo todo = getTodoById(id);
        todoRepository.delete(todo);
    }

    /**
     * Filter todos by status: completed, pending, important, or all
     */
    public List<Todo> filterTodos(String status) {
        log.info("Filtering todos by status: {}", status);
        return switch (status.toLowerCase()) {
            case "completed" -> todoRepository.findByCompleted(true);
            case "pending"   -> todoRepository.findByCompleted(false);
            case "important" -> todoRepository.findByImportant(true);
            default          -> todoRepository.findAll();
        };
    }
}
