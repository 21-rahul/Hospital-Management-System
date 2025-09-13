package com.springJpa.HospitalManagment.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {
    private final PasswordEncoder passwordEncoder;
    private final  JwtAuthFilter jwtAuthFilter;
    private final Oauth2SuccessHandler oauth2SuccessHandler;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.
                csrf(csrfConfig->csrfConfig.disable()).
                sessionManagement(sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).
                authorizeHttpRequests(auth->auth.
                requestMatchers("/public/**","/auth/**").permitAll().
//                requestMatchers("/admin/**").hasRole("ADMIN").
//                        requestMatchers("/doctors/**").
//                        hasAnyRole("DOCTOR,ADMIN")
//
                                anyRequest().authenticated()
                       ).
                addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class).
                oauth2Login(oAuth2 -> oAuth2
                        .failureHandler((request, response, exception) -> {
                            log.error("OAuth2 error: {}",exception.getMessage());
                        })
                        .successHandler(oauth2SuccessHandler)
                );

        ;
//        .formLogin(Customizer.withDefaults()); commented because we don't need by default form login
        return httpSecurity.build();
    }


}
