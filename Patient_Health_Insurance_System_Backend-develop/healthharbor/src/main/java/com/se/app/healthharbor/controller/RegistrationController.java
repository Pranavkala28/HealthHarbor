package com.se.app.healthharbor.controller;

import com.mysql.cj.util.StringUtils;
import com.se.app.healthharbor.dao.UserRepository;
import com.se.app.healthharbor.model.User;
import com.se.app.healthharbor.request.login.SignUpRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class RegistrationController {

    @Autowired private UserRepository userRepository;
    @Autowired private BCryptPasswordEncoder bCryptPasswordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> signup(@Valid @RequestBody User userRequest) {
        String userName = userRequest.getUsername();
        User existinguser = userRepository.findByUsername(userName);
        if (existinguser != null) {
            return ResponseEntity.badRequest().body("User with username " +userName+ " already exists. Please login.");
        }

        User newUser = new User(userRequest);
        if (!StringUtils.isNullOrEmpty(newUser.getPassword())) {
            newUser.setPassword(bCryptPasswordEncoder.encode(newUser.getPassword()));
        }

        userRepository.save(newUser);
        return ResponseEntity.ok().build();
    }
}
