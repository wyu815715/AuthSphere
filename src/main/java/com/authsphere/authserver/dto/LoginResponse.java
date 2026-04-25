package com.authsphere.authserver.dto;


import lombok.Data;

@Data
public class LoginResponse {
    private String accessToken;
    private String refreshToken;

//    private Long id;
//    private String username;
//    private String email;

}
