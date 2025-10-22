
package com.resume_ecosystem_backend.controller;

import com.resume_ecosystem_backend.model.User;
import com.resume_ecosystem_backend.service.AuthService;
import com.resume_ecosystem_backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthService authService;

    public AuthController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user){
        if(userService.findByEmail(user.getEmail()) != null){
            return ResponseEntity.badRequest().body("Email already exists");
        }
        User created = userService.createUser(user);
        created.setPasswordHash(null);
        return ResponseEntity.ok(created);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req){
        String token = authService.login(req.getEmail(), req.getPassword());
        if(token == null) return ResponseEntity.status(401).body("Invalid credentials");
        return ResponseEntity.ok(new AuthResponse(token));
    }

    record LoginRequest(String email, String password) {}
    record AuthResponse(String token) {}
}
