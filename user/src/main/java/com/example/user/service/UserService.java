package com.example.user.service;

import com.example.user.model.User;

import java.util.List;

public interface UserService {
    
    User createUser(User user);


    List<User> getUsers();

    User getUserById(Integer userId);
}
