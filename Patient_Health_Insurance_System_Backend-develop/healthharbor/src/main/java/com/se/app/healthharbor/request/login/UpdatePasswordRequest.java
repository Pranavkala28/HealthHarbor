package com.se.app.healthharbor.request.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class UpdatePasswordRequest {
    @Email
    @NotEmpty(message = "username cannot be empty")
    private String username;
    @NotEmpty(message = "Password cannot be empty")
    private String newpassword;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNewpassword() {
        return newpassword;
    }

    public void setNewpassword(String newpassword) {
        this.newpassword = newpassword;
    }
}
