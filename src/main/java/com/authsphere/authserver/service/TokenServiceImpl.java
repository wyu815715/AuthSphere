package com.authsphere.authserver.service;

import com.authsphere.authserver.security.JwtUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
public class TokenServiceImpl implements TokenService{

    @Override
    public String generateToken(String username,
                                String clientId,
                                List<String> authorities) {

        return JwtUtil.generateToken(username, clientId, authorities);
    }

    @Override
    public String generateRefreshToken(String username) {
        return UUID.randomUUID().toString();
    }
}
