package com.example.demo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/demo")
    String demo() {
        return "working";
    }

    @GetMapping("/users")
    public List<Users> getAllUsers() {
        return this.userService.getAllUsers();
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Users user) {
        boolean created = this.userService.registerUser(user);
        if (!created) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("email already exist");
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Registration successful");
    }
}