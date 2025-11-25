package be.skenteridis.todoapi.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterDTO {
    @NotBlank(message = "Username can't be blank!")
    @Size(min = 3, max = 50, message = "Username must be between 3-50 chars!")
    private String username;

    @NotBlank(message = "Email can't be blank!")
    @Email(message = "Email isn't valid!")
    private String email;

    @NotBlank(message = "Password can't be blank!")
    @Size(min = 10, message = "Password must be at least 10 chars long!")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
