package com.suraj.crudapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suraj.crudapp.dto.UserDTO;
import com.suraj.crudapp.entity.User;
import com.suraj.crudapp.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;


    private UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/create")
    public UserDTO createUser(@RequestBody User user){
        System.out.println("req body: "+user);
        return userService.createUser(user);
    }

    @GetMapping("/all")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id){
        return userService.getUserById(id);
    }

    @PostMapping("/update/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user){
        return userService.updateUser(id, user);
    }

    @GetMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }


    
}
