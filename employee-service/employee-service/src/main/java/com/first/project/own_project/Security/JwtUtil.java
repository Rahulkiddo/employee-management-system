//package com.first.project.own_project.Security;
//
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//
//import java.nio.charset.StandardCharsets;
//import java.security.Key;
//
//public class JwtUtil {
//
//  //  private final String secret = "your-very-secure-secret-key"; // must match token issuer
//	public static final String SECRET = "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437";
//
//    public Claims getClaims(String token) {
// //       Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
//		 return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody();
//
//        //        return Jwts.parserBuilder()
////                .setSigningKey(key)
////                .build()
////                .parseClaimsJws(token)
////                .getBody();
//    }
//}
//
