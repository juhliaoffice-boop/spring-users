package org.example.users.controller;

import jakarta.validation.Valid;
import org.example.users.model.User;
//import org.example.users.repository.UserRepository;
import org.example.users.repository.UserRepository;
import org.example.users.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getUsers(@RequestParam(required = false) Boolean withCreditCard) {
        return userService.getUsers(withCreditCard);
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        User newUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

}
