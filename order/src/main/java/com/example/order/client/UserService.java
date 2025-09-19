package com.example.order.client;

import com.example.order.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user")
public interface UserService {

    @GetMapping("/get-user-by-id/{userId}")
     ResponseEntity<User> getUserById(@PathVariable Integer userId);

}
