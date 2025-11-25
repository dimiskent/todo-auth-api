package be.skenteridis.todoapi.mapper;

import be.skenteridis.todoapi.dto.RegisterDTO;
import be.skenteridis.todoapi.model.User;

public class UserMapper {
    public User toUser(RegisterDTO dto, String hashedPassword) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(hashedPassword);
        return user;
    }
}
