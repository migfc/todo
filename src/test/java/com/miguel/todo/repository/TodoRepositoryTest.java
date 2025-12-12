package com.miguel.todo.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import com.miguel.todo.model.Todo;

@DataJpaTest
@ActiveProfiles("test")
public class TodoRepositoryTest {

    @Autowired
    private TodoRepository todoRepository;

    @Test
    void shouldSaveAndLoadTodo() {
        Todo todo = new Todo("Estudar JPA", "Praticar testes", false);

        // salvar
        Todo saved = todoRepository.save(todo);

        assertThat(saved.getId()).isNotNull();

        // buscar
        Optional<Todo> found = todoRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Estudar JPA");
        assertThat(found.get().getDescription()).isEqualTo("Praticar testes");
        assertThat(found.get().isCompleted()).isFalse();
    }
}
