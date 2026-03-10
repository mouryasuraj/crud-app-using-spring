package com.suraj.crudapp.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.suraj.crudapp.dto.UserDTO;
import com.suraj.crudapp.entity.User;
import com.suraj.crudapp.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserDTO createUser(User user){
        System.out.println("req body 1: "+user.getEmail());
        User savedUser = userRepository.save(user);
        return new UserDTO(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUserById(Long id){
        return userRepository.findById(id).orElseThrow();
    }

    public User updateUser(Long id, User user){
        User existingUser = userRepository.findById(id).orElseThrow(); 

        existingUser.setEmail(user.getEmail());
        existingUser.setName(user.getName());
        return userRepository.save(existingUser);
    }

    public String deleteUser(Long id){
         userRepository.deleteById(id);
        return "User deleted successfully";
    }


    
}
