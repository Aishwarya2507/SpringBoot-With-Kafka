package com.SpringBootCrudAPI.s.WithKakfa.controller;


import com.SpringBootCrudAPI.s.WithKakfa.model.User;
import com.SpringBootCrudAPI.s.WithKakfa.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    // Create New User:
    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    // Get ALL Users List:
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    // Get User By ID:
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return userService.getUserById(id);
    }

    // Update User By ID:
    @PutMapping("/{id}")
    public  User updateUser(@PathVariable Long id, @RequestBody User user){
        return userService.updateUser(id, user);
    }

    // Delete User By ID:
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }


}
