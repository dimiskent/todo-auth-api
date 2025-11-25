package be.skenteridis.todoapi.repository;

import be.skenteridis.todoapi.model.Todo;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByUserId(Long userId);
    Todo findByUserIdAndId(Long userId, Long id);
    @Transactional
    void deleteByUserIdAndId(Long userId, Long id);
    boolean existsByUserIdAndId(Long userId, Long id);
}
