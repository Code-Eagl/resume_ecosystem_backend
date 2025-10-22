
package com.resume_ecosystem_backend.controller;

import com.resume_ecosystem_backend.model.User;
import com.resume_ecosystem_backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAll(){ return userService.getAllUsers(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        User u = userService.getUserById(id);
        if(u==null) return ResponseEntity.notFound().build();
        u.setPasswordHash(null);
        return ResponseEntity.ok(u);
    }
}
