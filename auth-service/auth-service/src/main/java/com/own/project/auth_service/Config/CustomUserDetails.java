package com.own.project.auth_service.Config;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.own.project.auth_service.Entity.UserInfo;

public class CustomUserDetails implements UserDetails{
	
	private String userName;
	private String password;
	private String role;
	
	
	public CustomUserDetails(UserInfo userInfo) {
		this.userName = userInfo.getUserName();
		this.password = userInfo.getUserPassword();
		this.role = userInfo.getUserRole();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority("ROLE_" + role));
	//	return List.of(new SimpleGrantedAuthority(role));
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return password;
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return userName;
	}

}
