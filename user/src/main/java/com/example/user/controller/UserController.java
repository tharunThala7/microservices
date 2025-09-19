package com.example.user.controller;


import com.example.user.model.User;
import com.example.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;

    @PostMapping("/create-user")
    public ResponseEntity<User> addUser(@RequestBody User user){
        User userCreated  = userService.createUser(user);
        return ResponseEntity.ok(userCreated);

    }

    @GetMapping("/get-all-users")
    public ResponseEntity<List<User>> getUsers(){
        List<User> users  = userService.getUsers();
        return ResponseEntity.ok(users);

    }

    @GetMapping("/get-user-by-id/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable Integer userId){
        User user  = userService.getUserById(userId);
        return ResponseEntity.ok(user);

    }
}

