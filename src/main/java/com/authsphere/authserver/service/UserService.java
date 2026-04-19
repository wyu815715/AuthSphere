package com.authsphere.authserver.service;

import com.authsphere.authserver.entity.Permission;
import com.authsphere.authserver.entity.Role;
import com.authsphere.authserver.entity.User;
import com.authsphere.authserver.repository.RoleRepository;
import com.authsphere.authserver.repository.UserRepository;
import com.authsphere.authserver.security.JwtUtil;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class UserService {


    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final AuthCacheService cacheService;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, AuthCacheService cacheService){
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.cacheService = cacheService;
    }
 // register new user
    public User register(String username, String password, String email) {

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); // 加密密码
        user.setEmail(email);
        user.setCreatedAt(LocalDateTime.now());

        Role role = roleRepository.findByName("ROLE_USER")
                .orElseThrow();

        user.setRoles(Set.of(role));

        return userRepository.save(user);
    }


    /**
     * This method is response
     * @param username
     * @param password
     * @return
     */

    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        List<String> authorities = new ArrayList<>();

        for (Role role : user.getRoles()) {

            authorities.add(role.getName()); // ROLE_USER

            for (Permission permission : role.getPermissions()) {
                authorities.add(permission.getName()); // user:read
            }
        }

//        LoginResponse response = new LoginResponse();
//        response.setId(user.getId());
//        response.setUsername(user.getUsername());
//        response.setEmail(user.getEmail());
       // return response
       return JwtUtil.generateToken(user.getUsername(),authorities);
    }


    public void changeUserRole(String username, String roleName) {

        User user = userRepository.findByUsername(username)
                .orElseThrow();

        Role role = roleRepository.findByName(roleName)
                .orElseThrow();

        user.setRoles(Set.of(role));
        userRepository.save(user);

        // 🔥 Ticket
        cacheService.deleteAuthorities(username);
    }
}
