package com.example.spring_la_mia_pizzeria_security.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    
    @Bean
    GrantedAuthorityDefaults grantedAuthorityDefaults() {
        return new GrantedAuthorityDefaults("");
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
            .requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
            .requestMatchers("/login").permitAll()
            //.requestMatchers("/logout").permitAll()
            .requestMatchers("/pizzas/create").hasAuthority("ADMIN")
            .requestMatchers(HttpMethod.POST, "/pizzas/**").hasAuthority("ADMIN")
            .requestMatchers("/api/pizzas/**").hasAuthority("ADMIN")
            .requestMatchers("/pizzas", "/pizzas/**").hasAnyAuthority("USER", "ADMIN")
            .requestMatchers("/offers/create").hasAuthority("ADMIN")
            .requestMatchers(HttpMethod.POST, "/offers/**").hasAuthority("ADMIN")
            .requestMatchers("/api/offers/**").hasAuthority("ADMIN")
            .requestMatchers("/ingredients/create").hasAuthority("ADMIN")
            .requestMatchers(HttpMethod.POST, "/ingredients/**").hasAuthority("ADMIN")
            .requestMatchers("/api/ingredients/**").hasAuthority("ADMIN")
            //.anyRequest().authenticated()
            )
            .formLogin(form -> form
                //.loginPage("/login")
                .defaultSuccessUrl("/pizzas", true)
                .permitAll()
            )
            .logout(logout -> logout.permitAll());

        return http.build();
    }

    // @Bean
    // UserDetailsService userDetailsService() {
    //     return new DatabaseUserDetailService();
    // }

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}