package com.attendance.config;

import com.attendance.security.JwtAuthFilter;
import com.attendance.security.JwtUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public org.springframework.security.core.userdetails.UserDetailsService userDetailsService(com.attendance.repository.UserRepository userRepository) {
        return username -> {
            var userOpt = userRepository.findByUsername(username);
            if (userOpt.isEmpty()) throw new org.springframework.security.core.userdetails.UsernameNotFoundException("User not found");
            var user = userOpt.get();
            var authorities = user.getRoles().stream().map(org.springframework.security.core.authority.SimpleGrantedAuthority::new).toList();
            return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), authorities);
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtUtil jwtUtil, org.springframework.security.core.userdetails.UserDetailsService userDetailsService) throws Exception {
        var jwtFilter = new JwtAuthFilter(jwtUtil, userDetailsService);
        http.csrf().disable()
            .authorizeHttpRequests()
              .requestMatchers("/api/auth/**", "/api/health").permitAll()
              .anyRequest().authenticated()
            .and()
              .addFilterBefore(jwtFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
