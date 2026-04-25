package com.authsphere.authserver.controller;


import com.authsphere.authserver.dto.LoginRequest;
import com.authsphere.authserver.dto.LoginResponse;
import com.authsphere.authserver.entity.User;
import com.authsphere.authserver.service.ClientService;
import com.authsphere.authserver.service.TokenService;
import com.authsphere.authserver.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final ClientService clientService;
    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    public AuthController(UserService userService, ClientService clientService, TokenService tokenService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.clientService = clientService;
        this.tokenService = tokenService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public User register(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam String email) {
        System.out .println("   ...........................");

        return userService.register(username, password, email);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        // 1️⃣ 校验 client
        clientService.validate(
                request.getClientId(),
                request.getClientSecret()
        );

        /** 2️⃣ 用户登录（你原来的逻辑）
        User user = (User)authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword(),
                null
        ));*/

        return userService.login(
                request.getUsername(),
                request.getPassword(),
                request.getClientId() //
        );
    }


}
