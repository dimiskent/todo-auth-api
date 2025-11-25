package be.skenteridis.todoapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TodoRequestDTO {
    @NotBlank(message = "Title can't be blank!")
    @Size(min = 4, message = "Title must have at least 4 chars!")
    private String title;

    private boolean completed = false;

    public boolean getCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}