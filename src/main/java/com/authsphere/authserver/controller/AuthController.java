package com.authsphere.authserver.controller;


import com.authsphere.authserver.entity.User;
import com.authsphere.authserver.service.UserService;

import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam String email) {
        System.out .println("   ...........................");

        return userService.register(username, password, email);
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                               @RequestParam String password
                               ) {
        System.out .println("   ...........................");

        return userService.login(username, password);
    }


}
