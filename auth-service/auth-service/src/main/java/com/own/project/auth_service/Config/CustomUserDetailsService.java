package com.own.project.auth_service.Config;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.own.project.auth_service.Entity.UserInfo;
import com.own.project.auth_service.Repository.UserInfoRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	@Autowired
	private UserInfoRepository userInfoRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<UserInfo> credential = userInfoRepository.findByUserName(username);
		return credential.map(CustomUserDetails::new).orElseThrow(() -> new UsernameNotFoundException("User not found with Name -> "+username));
	}

}
