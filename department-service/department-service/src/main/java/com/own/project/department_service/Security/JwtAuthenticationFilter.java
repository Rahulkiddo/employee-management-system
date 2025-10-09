//package com.own.project.department_service.Security;
//
//
//import jakarta.servlet.ServletException;
//
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//
//import java.io.IOException;
//import java.util.Arrays;
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//	
//@Override
//protected void doFilterInternal(jakarta.servlet.http.HttpServletRequest request,
//		jakarta.servlet.http.HttpServletResponse response, jakarta.servlet.FilterChain filterChain)
//		throws ServletException, IOException {
//	System.out.println("Inside JwtAuthenticationFilter doFilterInternal");
//	String username = request.getHeader("X-User-Name");
//    String rolesHeader = request.getHeader("X-User-Roles");
//
//    if (username != null && rolesHeader != null) {
//        List<GrantedAuthority> authorities = Arrays.stream(rolesHeader.split(","))
//                .map(String::trim)
//                .map(SimpleGrantedAuthority::new)
//                .collect(Collectors.toList());
//
//        UsernamePasswordAuthenticationToken authentication =
//                new UsernamePasswordAuthenticationToken(username, null, authorities);
//
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//    }
//
//    filterChain.doFilter(request, response);
//}
//
//}
//
