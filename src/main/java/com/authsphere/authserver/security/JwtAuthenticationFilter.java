package com.authsphere.authserver.security;

import com.authsphere.authserver.entity.Permission;
import com.authsphere.authserver.entity.Role;
import com.authsphere.authserver.entity.User;
import com.authsphere.authserver.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    public JwtAuthenticationFilter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {



        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {

            String token = authHeader.substring(7);

            try {
                String username = JwtUtil.extractUsername(token);
                User user = userRepository.findByUsername(username).orElseThrow();
                List<SimpleGrantedAuthority> authorities = new ArrayList<>();

                for(Role role:user.getRoles()) {
                    authorities.add(new SimpleGrantedAuthority(role.getName()));
                    for(Permission permission: role.getPermissions()){
                        authorities.add(new SimpleGrantedAuthority(permission.getName()));
                    }

                }

                System.out.println("Authorities: " + authorities);

                // 👉
                SecurityContextHolder.getContext().setAuthentication(
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                authorities
                        )
                );


            } catch (Exception e) {
                System.out.println("Invalid token");
            }
        }

        filterChain.doFilter(request, response);
    }
}
