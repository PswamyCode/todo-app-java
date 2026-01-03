package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Todo entity operations.
 * Handles HTTP requests and delegates business logic to the service layer.
 */
@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    /**
     * Constructor injection for TodoService.
     * @param todoService the service for Todo operations
     */
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    /**
     * Creates a new Todo.
     *
     * @param todo the Todo entity to create
     * @return ResponseEntity with the created Todo and HTTP 201 status
     */
    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        Todo createdTodo = todoService.createTodo(todo);
        return new ResponseEntity<>(createdTodo, HttpStatus.CREATED);
    }

    /**
     * Retrieves all Todos.
     *
     * @return ResponseEntity with a list of all Todos and HTTP 200 status
     */
    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos() {
        List<Todo> todos = todoService.getAllTodos();
        return new ResponseEntity<>(todos, HttpStatus.OK);
    }

    /**
     * Retrieves a Todo by its ID.
     *
     * @param id the ID of the Todo to retrieve
     * @return ResponseEntity with the Todo and HTTP 200 status
     */
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
        Todo todo = todoService.getTodoById(id);
        return new ResponseEntity<>(todo, HttpStatus.OK);
    }

    /**
     * Updates an existing Todo.
     *
     * @param id the ID of the Todo to update
     * @param todoDetails the Todo entity containing updated fields
     * @return ResponseEntity with the updated Todo and HTTP 200 status
     */
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(@PathVariable Long id, @RequestBody Todo todoDetails) {
        Todo updatedTodo = todoService.updateTodo(id, todoDetails);
        return new ResponseEntity<>(updatedTodo, HttpStatus.OK);
    }

    /**
     * Deletes a Todo by its ID.
     *
     * @param id the ID of the Todo to delete
     * @return ResponseEntity with HTTP 204 status
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

