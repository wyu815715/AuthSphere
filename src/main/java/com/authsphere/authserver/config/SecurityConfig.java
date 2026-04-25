package com.authsphere.authserver.config;

import com.authsphere.authserver.repository.UserRepository;
import com.authsphere.authserver.security.CustomAccessDeniedHandler;
import com.authsphere.authserver.security.CustomAuthenticationEntryPoint;
import com.authsphere.authserver.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    //since spring 6 @Autowired is depressed
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter){
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, UserRepository userRepository) throws Exception {
        //since spring 6
        http.csrf(AbstractHttpConfigurer::disable).
                exceptionHandling(ex->
                         ex.authenticationEntryPoint(new CustomAuthenticationEntryPoint())
                        .accessDeniedHandler(new CustomAccessDeniedHandler()))

                        .authorizeHttpRequests(auth->auth
                        .requestMatchers("/auth/**", "/clients/**").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                ).
                addFilterBefore(jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class);;
        return http.build();
    }


}
