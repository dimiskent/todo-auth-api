package be.skenteridis.todoapi.service;

import be.skenteridis.todoapi.dto.TodoRequestDTO;
import be.skenteridis.todoapi.dto.TodoResponseDTO;
import be.skenteridis.todoapi.exception.TodoNotFoundException;
import be.skenteridis.todoapi.mapper.TodoMapper;
import be.skenteridis.todoapi.model.Todo;
import be.skenteridis.todoapi.model.User;
import be.skenteridis.todoapi.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository repository;
    private final TodoMapper mapper;
    public TodoService(TodoRepository repository) {
        this.repository = repository;
        this.mapper = new TodoMapper();
    }

    public List<Todo> getTodos(Long userId) {
        return repository.findByUserId(userId);
    }

    public Todo getTodoById(Long userId, Long id) {
        Todo todo = repository.findByUserIdAndId(userId, id);
        if(todo == null) throw new TodoNotFoundException("Todo not found!");
        else return todo;
    }

    public TodoResponseDTO createTodo(User user, TodoRequestDTO dto) {
        Todo todo = mapper.toTodo(dto);
        todo.setUser(user);
        return mapper.toDTO(repository.save(todo));
    }

    public void deleteTodo(Long userId, Long dto) {
        if(!repository.existsByUserIdAndId(userId, dto)) throw new TodoNotFoundException("Todo not found!");
        repository.deleteByUserIdAndId(userId, dto);
    }

    public TodoResponseDTO updateTodo(Long userId, Long id, TodoRequestDTO dto) {
        Todo todo = repository.findByUserIdAndId(userId, id);
        if(todo == null) throw new TodoNotFoundException("Todo not found!");
        todo.setTitle(dto.getTitle());
        todo.setCompleted(dto.getCompleted());
        return mapper.toDTO(repository.save(todo));
    }
}
