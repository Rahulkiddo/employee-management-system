package com.own.project.auth_service.Controller;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.own.project.auth_service.Entity.UserInfo;
import com.own.project.auth_service.Service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	AuthService authService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@PostMapping("/register")
	public String registerUser(@RequestBody UserInfo user) {
		return authService.registerNewUser(user);
	}
	
	@PostMapping("/token")
	public String generateToken(@RequestBody UserInfo user) {
		
		Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getUserPassword()));
		
	    if (authenticate.isAuthenticated()) {

	    	Collection<? extends GrantedAuthority> authorities = authenticate.getAuthorities();
	        List<String> roles = authorities.stream()
	            .map(GrantedAuthority::getAuthority)
	            .collect(Collectors.toList());

	        // Pass username and roles to token generator
	        return authService.generateToken(user.getUserName(), roles);
	    } else {
	        return "Invalid User Access";
	    }

		
//		if (authenticate.isAuthenticated()) {
//		return authService.generateToken(user.getUserName());
//		} else {
//			return "Invalid User Access";
//		}
	}
	
	@GetMapping("/validate")
	public String validateToken(@RequestParam("token") String token) {
		 authService.validateToken(token);
		 return "Token is valid";
	}

}
