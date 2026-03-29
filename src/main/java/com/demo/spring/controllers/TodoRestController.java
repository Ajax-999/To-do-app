package com.demo.spring.controllers;

import com.demo.spring.entity.Todo;
import com.demo.spring.services.TodoService;
import com.demo.spring.util.ResponseMessage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:8080"})
@Tag(name = "Todo API", description = "Endpoints for managing todos")
public class TodoRestController {

    @Autowired
    private TodoService todoService;

    @Operation(summary = "Get all todos")
    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos() {
        return ResponseEntity.ok(todoService.getAllTodos());
    }

    @Operation(summary = "Get todo by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTodoById(id));
    }

    @Operation(summary = "Filter todos by status: all | completed | pending | important")
    @GetMapping("/filter")
    public ResponseEntity<List<Todo>> filterTodos(
            @RequestParam(defaultValue = "all") String status) {
        return ResponseEntity.ok(todoService.filterTodos(status));
    }

    @Operation(summary = "Create a new todo")
    @PostMapping
    public ResponseEntity<Todo> addTodo(@Valid @RequestBody Todo todo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(todoService.createTodo(todo));
    }

    @Operation(summary = "Toggle completed status of a todo")
    @PutMapping("/{id}/toggle")
    public ResponseEntity<Todo> toggleCompleted(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.updateTodoStatus(id));
    }

    @Operation(summary = "Toggle important status of a todo")
    @PutMapping("/{id}/important")
    public ResponseEntity<Todo> toggleImportant(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.markImportant(id));
    }

    @Operation(summary = "Delete a todo")
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseMessage> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.ok(new ResponseMessage("Todo deleted successfully with id: " + id));
    }
}
