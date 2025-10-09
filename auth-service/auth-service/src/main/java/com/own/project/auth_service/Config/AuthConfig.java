package com.own.project.auth_service.Config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.own.project.auth_service.Entity.UserInfo;
import com.own.project.auth_service.Repository.UserInfoRepository;

@Configuration
@EnableWebSecurity
public class AuthConfig {
	
	@Autowired
	UserInfoRepository userInfoRepository;
	
    @Bean
    public UserDetailsService userDetailsService(){
        return new CustomUserDetailsService();
    }
    


//public UserInfo loadUserByUsername(String username) throws UsernameNotFoundException {
//    UserInfo user = userInfoRepository.findByUserName(username)
//        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//    return new UserInfo(
//        user.getUserName(),
//        user.getUserPassword(),
//        List.of(new SimpleGrantedAuthority(user.getUserRole())) 
//    );
//}

	
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf().disable()
                .authorizeHttpRequests()
                .requestMatchers( "/auth/register", "/auth/token", "/auth/validate").permitAll()
            //    		"/swagger-ui/**", "/v3/api-docs/**", "/swagger-resources/**", "/webjars/**").permitAll()
          //      .anyRequest().permitAll()
                .requestMatchers("/employee/**").hasAnyRole("employee", "admin")
                .requestMatchers("/department/**").hasAnyRole("manager", "admin")
           //     .anyRequest().authenticated()
                .and()
                .build();
    }
    
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authenticationProvider=new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService());
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }
	
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

}
