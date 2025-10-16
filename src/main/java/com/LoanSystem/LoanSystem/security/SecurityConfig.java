package com.LoanSystem.LoanSystem.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    
    @Autowired
    @Qualifier("userDetailsService")
    private UserDetailsService userDetailsService;
    
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> 
                auth.requestMatchers("/api/auth/**").permitAll()
                    .requestMatchers("/api/public/**").permitAll()
                    .requestMatchers("/api/admin/**").hasRole("SYSTEM_ADMIN")
                    .requestMatchers("/api/credit-manager/**").hasAnyRole("CREDIT_MANAGER", "SYSTEM_ADMIN")
                    .requestMatchers("/api/lpo/**").hasAnyRole("LOAN_PROCESSING_OFFICER", "SYSTEM_ADMIN")
                    .requestMatchers("/api/customers/**").hasAnyRole("CSA", "LOAN_PROCESSING_OFFICER", "CREDIT_MANAGER", "SYSTEM_ADMIN", "COMPLIANCE_OFFICER")
                    .requestMatchers("/api/loans/**").hasAnyRole("CSA", "LOAN_PROCESSING_OFFICER", "CREDIT_MANAGER", "SYSTEM_ADMIN", "COMPLIANCE_OFFICER")
                    .requestMatchers("/api/branch-manager/**").hasAnyRole("BRANCH_MANAGER", "CREDIT_MANAGER", "SYSTEM_ADMIN")
                    .requestMatchers("/api/loan-officer/**").hasAnyRole("LOAN_OFFICER", "BRANCH_MANAGER", "CREDIT_MANAGER", "SYSTEM_ADMIN")
                    .requestMatchers("/api/csa/**").hasAnyRole("CSA", "LOAN_OFFICER", "BRANCH_MANAGER", "CREDIT_MANAGER", "SYSTEM_ADMIN")
                    .requestMatchers("/api/compliance/**").hasAnyRole("COMPLIANCE_OFFICER", "SYSTEM_ADMIN")
                    .requestMatchers("/api/audit-logs/**").hasAnyRole("COMPLIANCE_OFFICER", "SYSTEM_ADMIN")
                    .anyRequest().authenticated()
            );
        
        http.authenticationProvider(authenticationProvider());
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
