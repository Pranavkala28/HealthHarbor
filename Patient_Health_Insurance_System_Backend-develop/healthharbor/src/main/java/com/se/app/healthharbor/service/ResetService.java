package com.se.app.healthharbor.service;

import com.se.app.healthharbor.request.login.UpdatePasswordRequest;
import com.se.app.healthharbor.request.login.ResetPasswordRequest;
import org.springframework.stereotype.Service;

@Service
public interface ResetService {
    boolean verifySecurityQuestions(ResetPasswordRequest resetPasswordRequest);

    boolean saveNewPassword(UpdatePasswordRequest updatePasswordRequest);

}
