package com.kunalgupte.buddyrentals.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

/**
 * Security configuration for BuddyRentals demo.
 * This config demonstrates:
 * 1. Role-based access (ADMIN, BUDDY, CUSTOMER)
 * 2. Stateless JWT-based authentication
 * 3. Modern Spring Security 6+ DSL
 */
@Configuration
public class SecurityConfig {

    // JWT filter will validate tokens for every request
    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(@Lazy JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    /**
     * Defines the main security filter chain.
     *
     * HttpSecurity is configured with:
     * - CSRF disabled (because we are stateless)
     * - Session management set to STATELESS
     * - Role-based route restrictions
     * - JWT filter inserted before UsernamePasswordAuthenticationFilter
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF protection for demo; not needed for JWT stateless APIs
                .csrf(csrf -> csrf.disable())

                // No HTTP session; every request must include JWT
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Define access rules for different endpoints
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")      // Only ADMINs can access
                        .requestMatchers("/api/buddy/**").hasRole("BUDDY")      // Only BUDDY can access
                        .requestMatchers("/api/customer/**").hasRole("CUSTOMER")// Only CUSTOMER can access
                        .anyRequest().authenticated()                           // All other requests require auth
                )

                // Add our custom JWT filter BEFORE Spring Security’s authentication filter
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Password encoder bean.
     *
     * We use BCrypt for hashing passwords.
     * Never store plain-text passwords in the database.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * AuthenticationManager bean.
     *
     * Needed if you want to authenticate username/password in your service
     * (e.g., login endpoint generates a JWT token).
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
