package com.miguel.todo.dto.todo;

public record TodoCreateDTO(String title, String description, boolean completed, int priority) { }
