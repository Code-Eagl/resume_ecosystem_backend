
package com.resumeecosystem.service;

import com.resumeecosystem.model.User;
import com.resumeecosystem.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthService(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    public String login(String email, String password) {
        User user = userService.findByEmail(email);
        if (user == null) return null;
        if (!userService.checkPassword(user, password)) return null;
        return jwtUtil.generateToken(String.valueOf(user.getUserId()));
    }
}
