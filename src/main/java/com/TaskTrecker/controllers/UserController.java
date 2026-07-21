package com.TaskTrecker.controllers;

import com.TaskTrecker.entities.Task;
import com.TaskTrecker.entities.User;
import com.TaskTrecker.models.TaskDTO;
import com.TaskTrecker.models.UserDTO;
import com.TaskTrecker.repositories.UserRepository;
import com.TaskTrecker.repositories.UserRepository;
import com.TaskTrecker.services.TaskService;
import com.TaskTrecker.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private final UserService userService;

    UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/users")
    List<User> all() {
        return userService.getAllUsers();
    }

    @PostMapping("/users")
    User newUser(@RequestBody UserDTO newUser){
        return userService.createUser(newUser);
    }

    @DeleteMapping("/users/{id}")
    void deleteUserById(@PathVariable Long id){
        userService.deleteUser(id);
    }

}
