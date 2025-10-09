//package com.own.project.department_service.Security;
//
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//@Configuration
//@EnableMethodSecurity()
//public class SecurityConfig {
//	
//    private static final Logger logger = LoggerFactory.getLogger(SecurityConfig.class);
//
//    @Bean
//    public JwtAuthenticationFilter jwtAuthenticationFilter() {
//        logger.info("Inside SecurityConfig jwtAuthenticationFilter");
//    	return new JwtAuthenticationFilter();
//    }
//    
//
//    @Bean
//       public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//    logger.info("Inside SecurityConfig securityFilterChain");
//
//           return http.csrf(csrf -> csrf.disable())
//                   .authorizeHttpRequests(auth -> auth
//                       .requestMatchers("/department/api/v1/**").permitAll()
//                       .anyRequest().authenticated()
//                   )
//                   .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                   .addFilterBefore(new JwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
//                   .build();
//       }
//   }
