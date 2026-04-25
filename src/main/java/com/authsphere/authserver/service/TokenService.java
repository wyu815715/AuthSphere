package com.authsphere.authserver.service;

import java.util.List;

public interface TokenService {
    String generateToken(String username,
                         String clientId,
                         List<String> authorities);

    String generateRefreshToken(String username);

}
