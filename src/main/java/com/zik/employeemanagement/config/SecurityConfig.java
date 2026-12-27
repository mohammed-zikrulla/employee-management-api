package com.zik.employeemanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpMethod;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder) {

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        UserDetails hr = User.builder()
                .username("hr")
                .password(passwordEncoder.encode("hr123"))
                .roles("HR")
                .build();

        UserDetails employee = User.builder()
                .username("employee")
                .password(passwordEncoder.encode("emp123"))
                .roles("EMPLOYEE")
                .build();

        return new InMemoryUserDetailsManager(admin, hr, employee);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

                .requestMatchers("/api/public/**").permitAll()

                .requestMatchers(HttpMethod.DELETE, "/api/employees/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.POST, "/api/employees")
                .hasAnyRole("ADMIN", "HR")

                .requestMatchers(HttpMethod.PATCH, "/api/employees/*/department")
                .hasAnyRole("ADMIN", "HR")

                .requestMatchers(HttpMethod.PATCH, "/api/employees/*/salary")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/employees/*/salary")
                .hasAnyRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/employees")
                .hasAnyRole("ADMIN", "HR")

                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}