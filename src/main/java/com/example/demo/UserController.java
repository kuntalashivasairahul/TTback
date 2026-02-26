package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityReturnValueHandler;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin(origins="*")
public class UserController{
    @Autowired
    UserRepository userRepo;
    @GetMapping("/demo")
    String demo(){
        return "working";
    }
    @GetMapping("/users")
    public List<Users> getAllUsers(){
        return this.userRepo.findAll();
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Users user){
        Users u=this.userRepo.findByEmail(user.getEmail());
        if(u!=null){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("email already exist");
        }
        this.userRepo.save(user);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Registration successful");
    }

}