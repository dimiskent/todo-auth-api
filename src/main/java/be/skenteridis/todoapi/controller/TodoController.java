package be.skenteridis.todoapi.controller;

import be.skenteridis.todoapi.dto.TodoRequestDTO;
import be.skenteridis.todoapi.model.Todo;
import be.skenteridis.todoapi.model.User;
import be.skenteridis.todoapi.service.TodoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/todos")
@Validated
public class TodoController {
    private final TodoService service;
    public TodoController(TodoService todoService) {
        service = todoService;
    }

    @GetMapping
    public ResponseEntity<?> getTodos(@AuthenticationPrincipal User user) {
        List<Todo> todos = service.getTodos(user.getId());
        return todos.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(todos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTodoById(@AuthenticationPrincipal User user, @Positive @PathVariable Long id) {
        return ResponseEntity.ok(service.getTodoById(user.getId(), id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTodo(@AuthenticationPrincipal User user, @Positive @PathVariable Long id) {
        service.deleteTodo(user.getId(), id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Todo deleted successfully!"));
    }

    @PostMapping
    public ResponseEntity<?> createTodo(@AuthenticationPrincipal User user, @Valid @RequestBody TodoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createTodo(user, dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTodo(@AuthenticationPrincipal User user, @Positive @PathVariable Long id, @Valid @RequestBody TodoRequestDTO dto) {
        return ResponseEntity.ok(service.updateTodo(user.getId(), id, dto));
    }
}
