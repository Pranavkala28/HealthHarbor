package com.se.app.healthharbor.controller;

import com.se.app.healthharbor.request.login.UpdatePasswordRequest;
import com.se.app.healthharbor.request.login.ResetPasswordRequest;
import com.se.app.healthharbor.service.ResetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PasswordResetController {

    @Autowired
    private ResetService resetService;

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@Valid @RequestBody ResetPasswordRequest resetPasswordRequest){
        boolean verified = resetService.verifySecurityQuestions(resetPasswordRequest);
        if(!verified){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Invalid security questions or answers");
        }
        return ResponseEntity.ok("Security questions verification successful");
    }
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@Valid @RequestBody UpdatePasswordRequest updatePasswordRequest){
        boolean reset = resetService.saveNewPassword(updatePasswordRequest);
        if(!reset){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to reset password");
        }
        return ResponseEntity.ok("Password reset successful");
    }

}
