package be.skenteridis.todoapi.mapper;

import be.skenteridis.todoapi.dto.TodoRequestDTO;
import be.skenteridis.todoapi.dto.TodoResponseDTO;
import be.skenteridis.todoapi.model.Todo;

public class TodoMapper {
    public Todo toTodo(TodoRequestDTO dto) {
        Todo todo = new Todo();
        todo.setTitle(dto.getTitle());
        return todo;
    }

    public TodoResponseDTO toDTO(Todo todo) {
        TodoResponseDTO dto = new TodoResponseDTO();
        dto.setId(todo.getId());
        dto.setCompleted(todo.getCompleted());
        dto.setTitle(todo.getTitle());
        return dto;
    }
}
