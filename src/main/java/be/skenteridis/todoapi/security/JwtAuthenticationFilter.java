package be.skenteridis.todoapi.security;

import be.skenteridis.todoapi.model.User;
import be.skenteridis.todoapi.repository.UserRepository;
import jakarta.servlet.GenericFilter;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import jakarta.servlet.*;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends GenericFilter {
    private final UserRepository repository;
    private final JwtUtils jwtUtils;
    public JwtAuthenticationFilter(UserRepository repository, JwtUtils jwtUtils) {
        this.repository = repository;
        this.jwtUtils = jwtUtils;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        String header = ((HttpServletRequest) request).getHeader("Authorization");

        if(header != null && header.startsWith("Bearer")) {
            String token = header.substring(7);
            if(jwtUtils.isValid(token)) {
                String email = jwtUtils.getSubject(token);
                User user = repository.findByEmail(email);
                if(user != null) {
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            user, null, Collections.emptyList()
                    );
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        }

        chain.doFilter(request, response);
    }
}
