package com.miguel.todo.repository;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miguel.todo.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, UUID> {
}
