package be.skenteridis.todoapi.service;

import be.skenteridis.todoapi.dto.LoginDTO;
import be.skenteridis.todoapi.dto.RegisterDTO;
import be.skenteridis.todoapi.exception.AlreadyExistingResourceException;
import be.skenteridis.todoapi.exception.InvalidCredentialsException;
import be.skenteridis.todoapi.mapper.UserMapper;
import be.skenteridis.todoapi.model.User;
import be.skenteridis.todoapi.repository.UserRepository;
import be.skenteridis.todoapi.security.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {
    private final UserRepository repository;
    private final UserMapper mapper;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtils jwtUtils;
    public AuthService(UserRepository repository, BCryptPasswordEncoder encoder, JwtUtils jwtUtils) {
        this.repository = repository;
        this.mapper = new UserMapper();
        this.encoder = encoder;
        this.jwtUtils = jwtUtils;
    }

    public void register(RegisterDTO dto) {
        if(repository.existsByEmail(dto.getEmail())) throw new AlreadyExistingResourceException("Email already exists!");
        if(repository.existsByUsername(dto.getUsername())) throw new AlreadyExistingResourceException("Username already exists!");
        User user = mapper.toUser(dto, encoder.encode(dto.getPassword()));
        repository.save(user);
    }

    public Map<String, String> login(LoginDTO dto) {
        User user = repository.findByEmail(dto.getEmail());
        if(user == null || !encoder.matches(dto.getPassword(), user.getPassword())) throw new InvalidCredentialsException("Invalid credentials");
        return Map.of("token", jwtUtils.generate(user.getEmail(), Map.of("userId", user.getId().toString())));
    }
}
