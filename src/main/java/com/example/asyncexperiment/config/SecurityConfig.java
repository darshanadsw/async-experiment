package com.example.asyncexperiment.config;

import com.example.asyncexperiment.security.JWTAuthenticationFilter;
import com.example.asyncexperiment.security.JWTAuthenticationProvider;
import com.example.asyncexperiment.security.JWTUtil;
import com.example.asyncexperiment.security.JwtValidationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private JWTUtil jwtUtil;
    private UserDetailsService userDetailsService;

    @Autowired
    public SecurityConfig(JWTUtil jwtUtil, UserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
        return daoAuthenticationProvider;
    }

    @Bean
    public JWTAuthenticationProvider jwtAuthenticationProvider() {
        return new JWTAuthenticationProvider(jwtUtil, userDetailsService);
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return new ProviderManager(List.of(daoAuthenticationProvider(), jwtAuthenticationProvider()));
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager, JWTUtil jwtUtil) throws Exception  {

        JWTAuthenticationFilter jwtAuthFilter = new JWTAuthenticationFilter(authenticationManager, jwtUtil);

        JwtValidationFilter jwtValidationFilter = new JwtValidationFilter(authenticationManager);

        http.authorizeHttpRequests(auth ->
                auth.requestMatchers("/auth/register").permitAll()
                        .anyRequest().authenticated())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf -> csrf.disable())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterAfter(jwtValidationFilter, JWTAuthenticationFilter.class);

        return http.build();
    }

    /** In memeory user details manager *
     *
     * @return UserDetailsService
     */
//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
//        UserDetails user1 = User.withUsername("darshana")
//                //.password("{bcrypt}" + new BCryptPasswordEncoder().encode("123"))
//                .password(passwordEncoder.encode("123"))
//                .roles("ADMIN")
//                .build();
//        UserDetails user2 = User.withUsername("sathiru")
//                //.password("{bcrypt}" + new BCryptPasswordEncoder().encode("123"))
//                .password(passwordEncoder.encode("123"))
//                .roles("USER")
//                .build();
//
//        return new InMemoryUserDetailsManager(user1, user2);
//    }
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/login", "/login/**", "/error").permitAll()  // Allow login page access
//                        .requestMatchers("/auth/register").permitAll()  // Allow registration without authentication
//                        .requestMatchers("/h2-console/**").hasRole("ADMIN")
//                        .anyRequest().authenticated())
//                .csrf(csrf -> csrf
//                        .ignoringRequestMatchers("/h2-console/**", "/auth/register")  // Disable CSRF for H2 console and register endpoint
//                )
//                .headers(headers -> headers
//                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)  // Allow frames for H2 console
//                )
//                // Use form-based login with default login page
//                .formLogin(form -> form
//                        .defaultSuccessUrl("/h2-console", true)
//                        .permitAll()
//                )
//                // Keep HTTP Basic for API access
//                .httpBasic(Customizer.withDefaults());
//
//        return http.build();
//
//    }



}
