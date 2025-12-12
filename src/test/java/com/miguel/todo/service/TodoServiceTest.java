package com.miguel.todo.service;

import org.springframework.test.context.ActiveProfiles;

import com.miguel.todo.model.Todo;
import com.miguel.todo.repository.TodoRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ActiveProfiles("test")
public class TodoServiceTest {
 private TodoRepository repository;
    private TodoService service;

    @BeforeEach
    void setUp() {
        repository = mock(TodoRepository.class);
        service = new TodoService(repository);
    }

    @Test
    void testFindAll() {
        List<Todo> todos = Arrays.asList(
                new Todo("A", "desc1", false),
                new Todo("B", "desc2", true)
        );

        when(repository.findAll()).thenReturn(todos);

        List<Todo> result = service.findAll();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testFindById_Found() {
        UUID id = UUID.randomUUID();
        Todo todo = new Todo("Test", "Desc", false);

        when(repository.findById(id)).thenReturn(Optional.of(todo));

        Todo result = service.findById(id);

        assertNotNull(result);
        assertEquals("Test", result.getTitle());
    }

    @Test
    void testFindById_NotFound() {
        UUID id = UUID.randomUUID();

        when(repository.findById(id)).thenReturn(Optional.empty());

        Todo result = service.findById(id);

        assertNull(result);
    }

    @Test
    void testCreate() {
        Todo todo = new Todo("New", "Desc", false);

        when(repository.save(todo)).thenReturn(todo);

        Todo result = service.create(todo);

        assertEquals(todo, result);
        verify(repository).save(todo);
    }

    @Test
    void testUpdate_Found() {
        UUID id = UUID.randomUUID();

        Todo existing = new Todo("Old", "OldDesc", false);
        Todo updated = new Todo("New", "NewDesc", true);

        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.save(any(Todo.class))).thenReturn(existing);

        Todo result = service.update(id, updated);

        assertNotNull(result);
        assertEquals("New", existing.getTitle());
        assertEquals("NewDesc", existing.getDescription());
        assertTrue(existing.isCompleted());

        verify(repository).save(existing);
    }

    @Test
    void testUpdate_NotFound() {
        UUID id = UUID.randomUUID();
        Todo newTodo = new Todo("X", "Y", false);

        when(repository.findById(id)).thenReturn(Optional.empty());

        Todo result = service.update(id, newTodo);

        assertNull(result);
        verify(repository, never()).save(any());
    }

    @Test
    void testDelete() {
        UUID id = UUID.randomUUID();

        service.delete(id);

        verify(repository).deleteById(id);
    }
}
