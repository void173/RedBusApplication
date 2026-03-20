package com.example.REDBUS_Sprint.Controller;

import com.example.REDBUS_Sprint.Entity.Role;
import com.example.REDBUS_Sprint.Entity.Users;
import com.example.REDBUS_Sprint.Repository.UserRepository;
import com.example.REDBUS_Sprint.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public ResponseEntity<Users> register(@RequestBody Users user) {
            return ResponseEntity.ok(service.registerUser(user));
    }
}
