package com.example.REDBUS_Sprint.Service;

import com.example.REDBUS_Sprint.Entity.Role;
import com.example.REDBUS_Sprint.Entity.Users;
import com.example.REDBUS_Sprint.Exceptions.ResourceNotFoundException;
import com.example.REDBUS_Sprint.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private UserRepository repository;

    public Users registerUser(Users u){
        Optional<Users> user = repository.findByUsername(u.getUsername());
        if (user.isPresent()){
            throw new ResourceNotFoundException("User already exists.");
        }
        u.setPassword(encoder.encode(u.getPassword()));

        if (u.getRole() == null) {
            u.setRole(Role.ROLE_CUSTOMER);
        }
        return repository.save(u);
    }
}
