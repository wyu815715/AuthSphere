package com.authsphere.authserver.dto;


import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;

    private String clientId;
    private String clientSecret;
}
