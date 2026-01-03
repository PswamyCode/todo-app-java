package com.example.todo.service;

import com.example.todo.entity.Todo;
import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for Todo entity operations.
 * Handles business logic and delegates data access to the repository.
 */
@Service
@Transactional
public class TodoService {

    private final TodoRepository todoRepository;

    /**
     * Constructor injection for TodoRepository.
     * @param todoRepository the repository for Todo entities
     */
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    /**
     * Creates a new Todo entity.
     *
     * @param todo the Todo entity to create
     * @return the created Todo entity with generated ID
     * @throws IllegalArgumentException if todo is null or title is null/empty
     */
    @Transactional
    public Todo createTodo(Todo todo) {
        validateTodo(todo);
        return todoRepository.save(todo);
    }

    /**
     * Retrieves all Todo entities.
     *
     * @return a list of all Todo entities
     */
    @Transactional(readOnly = true)
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    /**
     * Retrieves a Todo entity by its ID.
     *
     * @param id the ID of the Todo to retrieve
     * @return the Todo entity
     * @throws TodoNotFoundException if the Todo with the given ID is not found
     * @throws IllegalArgumentException if id is null
     */
    @Transactional(readOnly = true)
    public Todo getTodoById(Long id) {
        validateId(id);
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo not found with id: " + id));
    }

    /**
     * Updates an existing Todo entity.
     *
     * @param id the ID of the Todo to update
     * @param todoDetails the Todo entity containing updated fields
     * @return the updated Todo entity
     * @throws TodoNotFoundException if the Todo with the given ID is not found
     * @throws IllegalArgumentException if id is null or todoDetails is null/invalid
     */
    @Transactional
    public Todo updateTodo(Long id, Todo todoDetails) {
        validateId(id);
        validateTodo(todoDetails);

        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo not found with id: " + id));

        todo.setTitle(todoDetails.getTitle());
        todo.setDescription(todoDetails.getDescription());
        todo.setCompleted(todoDetails.isCompleted());

        return todoRepository.save(todo);
    }

    /**
     * Deletes a Todo entity by its ID.
     *
     * @param id the ID of the Todo to delete
     * @throws TodoNotFoundException if the Todo with the given ID is not found
     * @throws IllegalArgumentException if id is null
     */
    @Transactional
    public void deleteTodo(Long id) {
        validateId(id);
        if (!todoRepository.existsById(id)) {
            throw new TodoNotFoundException("Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }

    /**
     * Validates that a Todo entity is not null and has required fields.
     *
     * @param todo the Todo entity to validate
     * @throws IllegalArgumentException if todo is null or title is null/empty
     */
    private void validateTodo(Todo todo) {
        if (todo == null) {
            throw new IllegalArgumentException("Todo cannot be null");
        }
        if (todo.getTitle() == null || todo.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Todo title cannot be null or empty");
        }
    }

    /**
     * Validates that an ID is not null.
     *
     * @param id the ID to validate
     * @throws IllegalArgumentException if id is null
     */
    private void validateId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Todo ID cannot be null");
        }
    }
}

