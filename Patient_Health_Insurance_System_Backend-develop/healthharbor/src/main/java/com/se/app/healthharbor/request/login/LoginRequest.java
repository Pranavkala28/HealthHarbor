package com.se.app.healthharbor.request.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class LoginRequest {

    /** Send username and password to get details about the user from userdb*/
    @Email
    @NotEmpty(message = "Username cannot be empty")
    private String username;

    private String password;

    private Boolean googleLogin;

    public LoginRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getGoogleLogin() {
        return googleLogin;
    }

    public void setGoogleLogin(Boolean googleLogin) {
        this.googleLogin = googleLogin;
    }

    @Override
    public String toString() {
        return "LoginRequest{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", googleLogin=" + googleLogin +
                '}';
    }
}
