package com.miguel.todo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.miguel.todo.model.Todo;
import com.miguel.todo.repository.TodoRepository;

@Service
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> findAll() {
        return repository.findAll();
    }

    public Todo findById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    public Todo create(Todo todo) {
        return repository.save(todo);
    }

    public Todo update(UUID id, Todo newTodo) {
        Todo todo = repository.findById(id).orElse(null);
        if (todo == null)
            return null;
        todo.setTitle(newTodo.getTitle());
        todo.setDescription(newTodo.getDescription());
        todo.setCompleted(newTodo.isCompleted());

        return repository.save(todo);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}