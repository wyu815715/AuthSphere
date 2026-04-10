package com.authsphere.authserver.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
public class AuthCacheService {

    private final StringRedisTemplate redisTemplate;

    public AuthCacheService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }



    /**
     * Liest alle gespeicherten Authorities (z. B. Rollen/Berechtigungen) eines Benutzers aus Redis.
     * <p>
     * Verwendet den Redis-List-Key im Format {@code auth:<userName>} und gibt alle Listeneinträge
     * vom ersten bis zum letzten Element zurück.
     *
     * @param userName der Benutzername, dessen Authorities aus dem Cache geladen werden
     * @return eine Liste der Authorities; kann {@code null} sein, wenn kein Eintrag in Redis existiert
     */

    public List<String> getAuthorities(String userName){
        List<String> authoritiesList = redisTemplate.opsForList().range("auth:"+userName,0,-1);
        return authoritiesList;
    }


    public void saveAuthorities(String username, List<String> authorities) {
        String key = "auth:" + username;
        redisTemplate.delete(key);
        redisTemplate.opsForList().rightPushAll(key, authorities);
        redisTemplate.expire(key, Duration.ofMinutes(30));
    }

    public void deleteAuthorities(String username) {
        redisTemplate.delete("auth:" + username);
    }


}
