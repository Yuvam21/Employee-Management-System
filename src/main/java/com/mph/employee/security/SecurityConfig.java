package com.mph.employee.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.mph.employee.DAO.UserRepository;
import com.mph.employee.model.User;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig
{
	
    private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);
	
//	private final JwtAuthenticationFilter jwtAuthFilter;
    private final JwtAuthenticationEntryPoint jwtAuthEntryPoint;
    
    public SecurityConfig(JwtAuthenticationEntryPoint jwtAuthEntryPoint)
    {
//    	this.jwtAuthFilter = jwtAuthFilter;
    	this.jwtAuthEntryPoint = jwtAuthEntryPoint;
    }
    
    private static final String[] ADMIN_ENDPOINTS = {
            "/admin/**","/css/admin/**","/api/admin/**"
        };
    
    private static final String[] EMPLOYEE_ENDPOINTS = {
            "/employee/**", "/css/employee/**","/api/employee/**"
        };
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,JwtAuthenticationFilter jwtAuthFilter) throws Exception {
        log.info("Configuring security filter chain");
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
            	.requestMatchers("/login", "/auth/**","/WEB-INF/views/**", "/css/**", "/js/**", "/images/**", "/favicon.ico","/api/auth/**").permitAll()
                .requestMatchers(ADMIN_ENDPOINTS).hasRole("Admin")
                .requestMatchers(EMPLOYEE_ENDPOINTS).hasRole("Employee")
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(exception -> exception.authenticationEntryPoint(jwtAuthEntryPoint))
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
        .logout(logout -> logout
        		.logoutUrl("/logout")
        		.logoutSuccessUrl("/login")
        		.deleteCookies("JWT_TOKEN","REFRESH_TOKEN")
        		.invalidateHttpSession(true));

        log.info("Security filter chain configured successfully");
        return http.build();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(JwtTokenUtil jwtTokenUtil,
                                                           UserDetailsService userDetailsService) {
        return new JwtAuthenticationFilter(jwtTokenUtil, userDetailsService);
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception 
    {
        return configuration.getAuthenticationManager();
    }

}   

