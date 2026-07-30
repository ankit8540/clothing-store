package com.clothing_store.auth_service.config;

import com.clothing_store.auth_service.security.CustomerUserDetails;
import com.clothing_store.auth_service.security.CustomerUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.requestMatchers(
                        "/api/v1/auth/**"
                ).permitAll()
                        .anyRequest().authenticated()
                );
                return http.build();
    }

    @Bean
    public AuthenticationProvider  authenticationProvider(CustomerUserDetailsService customerUserDetailsService,
                                                          PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider= new DaoAuthenticationProvider();


        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(customerUserDetailsService);

        return provider;
    }

    @Bean
    public AuthenticationManager  authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
