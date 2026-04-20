package com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Controller;

import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Entity.User;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Repository.UserRepository;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.Security.JwtUtil;
import com.CollaborativeTaskManager.RealTime_Collaborative.Task.Manager.dto.LoginRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginRequest request) {


        if (userRepository.findByEmail(request.getEmail()) != null) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("error", "User already exists"));
        }


        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {


        User user = userRepository.findByEmail(request.getEmail());

        if (user == null) {
            return ResponseEntity
                    .status(401)
                    .body(Map.of("error", "User not found"));
        }


        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity
                    .status(401)
                    .body(Map.of("error", "Invalid credentials"));
        }


        String token = jwtUtil.generateToken(user.getEmail());

        return ResponseEntity.ok(Map.of("token", token));
    }
}