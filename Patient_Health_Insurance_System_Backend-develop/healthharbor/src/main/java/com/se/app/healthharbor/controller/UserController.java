package com.se.app.healthharbor.controller;

import com.se.app.healthharbor.dao.UserRepository;
import com.se.app.healthharbor.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class UserController {

    @Autowired private UserRepository userRepository;

    @GetMapping("/all-users")
    public Iterable<User> getAllUsers() {
        System.out.println("Getting all users");
        Iterable<User> users = userRepository.findAll();

        System.out.println(users);
        return users;
    }

}