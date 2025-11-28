package com.example.javasemi.config;

import com.example.javasemi.models.User; // Corrected import
import com.example.javasemi.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer; // Added for csrf
import org.springframework.security.core.GrantedAuthority; // Added for roles
import org.springframework.security.core.authority.SimpleGrantedAuthority; // Added for roles
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Collection;
import java.util.Collections;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final UserRepository repo;

    public SecurityConfig(UserRepository repo) {
        this.repo = repo;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Load user from database
    @Bean
    public UserDetailsService userDetailsService() {
        return email -> { // Changed parameter name to email
            User user = repo.findByEmail(email); // Changed to findByEmail

            if (user == null) {
                throw new UsernameNotFoundException("User not found");
            }

            // Derive roles from is_admin field
            Collection<? extends GrantedAuthority> authorities;
            if (user.getAdmin()) {
                authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"));
            } else {
                authorities = Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
            }

            return new org.springframework.security.core.userdetails.User(
                    user.getEmail(), // Using email as username
                    user.getPassword(),
                    authorities
            );
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        return http
                .csrf(AbstractHttpConfigurer::disable) // Using method reference
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/index", "/index.html", "/register", "/contact", "/css/**", "/js/**", "/assets/**", "/images/**").permitAll()
                        .requestMatchers("/api/services/**").permitAll() // Still permit all for API
                        .requestMatchers("/messages", "/database", "/charts", "/calendar-crud").hasAnyRole("USER", "ADMIN") // Accessible by any authenticated user
                        .requestMatchers("/admin").hasRole("ADMIN") // Admin menu remains admin-only
                        .anyRequest().authenticated() // All other requests require authentication
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                .build();
    }
}
