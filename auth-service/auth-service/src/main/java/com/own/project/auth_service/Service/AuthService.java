package com.own.project.auth_service.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.own.project.auth_service.Config.AuthConfig;
import com.own.project.auth_service.Entity.UserInfo;
import com.own.project.auth_service.Repository.UserInfoRepository;

@Service
public class AuthService {
	
	@Autowired
	UserInfoRepository userInfoRepository;
	
	@Autowired
	AuthConfig authConfig;
	
	@Autowired
	JwtService jwtService;
	
	public String registerNewUser(UserInfo credential) {
		
		credential.setUserPassword(authConfig.passwordEncoder().encode(credential.getUserPassword()));
		userInfoRepository.save(credential);
		
		return "User Added Successfully";
	}
	
	public String generateToken(String userName, List<String> roles) {
		return jwtService.generateToken(userName, roles);
	}
	
	public void validateToken (String token) {
		jwtService.validateToken(token);
	}

}
