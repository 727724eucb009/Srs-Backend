// package com.examly.springapp.controller;

// import com.examly.springapp.model.User;
// import com.examly.springapp.security.JwtUtil;
// import com.examly.springapp.service.UserServiceImpl;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.web.bind.annotation.*;

// import java.util.HashMap;
// import java.util.Map;

// @RestController
// @RequestMapping("/api/auth")
// public class AuthController {

//     @Autowired
//     private UserServiceImpl userService;

//     @Autowired
//     private PasswordEncoder passwordEncoder;

//     @Autowired
//     private JwtUtil jwtUtil;

//     @PostMapping("/register")
//     public ResponseEntity<?> register(@RequestBody User user) {
//         if (userService.findByUsername(user.getUsername()) != null) {
//             return ResponseEntity.badRequest().body("Username already exists");
        // }
        
//         user.setPassword(passwordEncoder.encode(user.getPassword()));
//         User savedUser = userService.create(user);
        
//         if (savedUser != null) {
//             Map<String, Object> response = new HashMap<>();
//             response.put("message", "User registered successfully");
//             response.put("userId", savedUser.getUserId());
//             return ResponseEntity.ok(response);
//         }
//         return ResponseEntity.badRequest().body("Registration failed");
//     }

//     @PostMapping("/login")
//     public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
//         String username = loginRequest.get("username");
//         String password = loginRequest.get("password");

//         User user = userService.findByUsername(username);
//         if (user != null && passwordEncoder.matches(password, user.getPassword())) {
//             String token = jwtUtil.generateToken(username, user.getRole());
            
//             Map<String, Object> response = new HashMap<>();
//             response.put("token", token);
//             response.put("role", user.getRole());
//             response.put("userId", user.getUserId());
            
//             return ResponseEntity.ok(response);
//         }
//         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
//     }
// }