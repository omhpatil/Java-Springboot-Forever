package com.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfigurer {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // here logic to customize security in our app
        http.authorizeHttpRequests((request) -> request
                        .requestMatchers("/", "/login-check", "/contact-us").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(withDefaults())
                .httpBasic(withDefaults());
        return http.build();
    }
}

//| Configuration                | Mainly used for            | Typical client         |
//| ---------------------------- | -------------------------- | ---------------------- |
//| `.formLogin(withDefaults())` | Form-based login + session | 🌐 Browser             |
//| `.httpBasic(withDefaults())` | HTTP Basic authentication  | 🔧 Postman/API clients |