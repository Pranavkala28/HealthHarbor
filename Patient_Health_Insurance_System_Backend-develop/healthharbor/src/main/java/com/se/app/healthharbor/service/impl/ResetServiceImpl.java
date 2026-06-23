package com.se.app.healthharbor.service.impl;

import com.se.app.healthharbor.dao.UserRepository;
import com.se.app.healthharbor.request.login.UpdatePasswordRequest;
import com.se.app.healthharbor.model.User;
import com.se.app.healthharbor.request.login.ResetPasswordRequest;
import com.se.app.healthharbor.service.ResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ResetServiceImpl implements ResetService {

    @Autowired private UserRepository userRepository;
    @Autowired private BCryptPasswordEncoder bCryptPasswordEncoder;
    @Override
    public boolean verifySecurityQuestions(ResetPasswordRequest resetPasswordRequest) {
        User user = userRepository.findByUsername(resetPasswordRequest.getUsername());
        if(user == null) {
            return false;
        }
        if (resetPasswordRequest.getSecurityQuestion1() == null || resetPasswordRequest.getSecurityQuestion2() == null) {
            return false;
        }
        if(!user.getSecurityQuestion1().equalsIgnoreCase(resetPasswordRequest.getSecurityQuestion1())
                || !user.getSecurityAnswer1().equalsIgnoreCase(resetPasswordRequest.getSecurityAnswer1())){
            return false;
        }
        if(!user.getSecurityQuestion2().equalsIgnoreCase(resetPasswordRequest.getSecurityQuestion2())
                || !user.getSecurityAnswer2().equalsIgnoreCase(resetPasswordRequest.getSecurityAnswer2())){
            return false;
        }
        return true;
    }


    @Override
    public boolean saveNewPassword(UpdatePasswordRequest updatePasswordRequest) {
        User user = userRepository.findByUsername(updatePasswordRequest.getUsername());
        if(user == null) {
            return false;
        }
        user.setPassword(bCryptPasswordEncoder.encode(updatePasswordRequest.getNewpassword()));
        userRepository.save(user);
        return true;
    }
}
