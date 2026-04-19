package com.authsphere.authserver.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("user")

public class UserController {

    @GetMapping("/username")
    public Map<String, Object> getContext(){
        Object userAuthentication = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();
        assert userAuthentication != null;
        return Map.of("me",userAuthentication);
    }


    @GetMapping("/read")
    @PreAuthorize("hasAuthority('user:read')")
    public String read() {
        return "read success";
    }

    @GetMapping("/delete")
    @PreAuthorize("hasAuthority('user:delete')")
    public String delete() {
        return "delete success";
    }


}
