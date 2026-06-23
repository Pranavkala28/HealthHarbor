package com.se.app.healthharbor.controller;

import com.se.app.healthharbor.dao.UserRepository;
import com.se.app.healthharbor.model.User;

import com.se.app.healthharbor.request.login.LoginRequest;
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
public class LoginController {

    @Autowired private UserRepository userRepository;
    @Autowired private BCryptPasswordEncoder bCryptPasswordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        System.out.println("Login received : " + loginRequest);
        try {
            /** Check if user exists */
            User existingUser = userRepository.findByUsername(loginRequest.getUsername());
            if (existingUser == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }

            Boolean googleLogin = loginRequest.getGoogleLogin();
            String password = loginRequest.getPassword();

            /** Check if password is empty*/
            if (password.isEmpty()) {
                if (googleLogin) {
                    return new ResponseEntity<>(existingUser.getRole(), HttpStatus.OK);
                } else {
                    return ResponseEntity.badRequest().build();
                }
            }

            /** Check if password matches existing user*/
            if (bCryptPasswordEncoder.matches(password, existingUser.getPassword())) {
                return new ResponseEntity<>(existingUser.getRole(), HttpStatus.OK);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Error");
        }
        return ResponseEntity.badRequest().body("Invalid request");
    }
}
