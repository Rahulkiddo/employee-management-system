package com.own.project.api_gateway.Filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ServerWebExchange;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.own.project.api_gateway.Util.JwtUtil;

import io.jsonwebtoken.Claims;

@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {
	
    private static final Logger logger = LoggerFactory.getLogger(AuthenticationFilter.class);

    
	@Autowired
	private RouteValidator validator;

//	@Autowired
//	private RestTemplate template;
	
	@Autowired
	private JwtUtil jwtUtil;

	public AuthenticationFilter() {
		super(Config.class);
	}

	@Override
	public GatewayFilter apply(Config config) {
		return ((exchange, chain) -> {
			if (validator.isSecured.test(exchange.getRequest())) {
				// header contains token or not
				if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
					throw new RuntimeException("missing authorization header");
				}
				
				String authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);

				logger.info("authHeader "+authHeader);

				if (authHeader != null && authHeader.startsWith("Bearer ")) {
					logger.info("authHeader inside if "+authHeader);
					authHeader = authHeader.substring(7);
				}
				try {
					logger.info("1 ");

//	                    //REST call to AUTH service
//	                    template.getForObject("http://AUTH-SERVICE//validate?token" + authHeader, String.class);
//					jwtUtil.validateToken(authHeader);
					logger.info("2 ");

                    jwtUtil.validateToken(authHeader);
					logger.info("3 "+authHeader);

                    Claims claims = jwtUtil.getClaims(authHeader);
					logger.info("4 ");


                    String username = claims.getSubject();
					logger.info("5 "+ username);

                    List<String> roles = claims.get("roles", List.class);
					logger.info("6 "+roles);


                    logger.info("Authenticated user: {}", username);
                    logger.info("Roles: {}", roles);

                    // Forward roles and username to downstream services
                    ServerWebExchange modifiedExchange = exchange.mutate()
                        .request(builder -> builder
                            .header("X-User-Name", username)
                            .header("X-User-Roles", String.join(",", roles))
                        )
                        .build();

                    return chain.filter(modifiedExchange);


				} catch (Exception e) {
					System.out.println("invalid access...!");
					throw new RuntimeException("un authorized access to application");
				}
			}
			logger.info("2 ");
			return chain.filter(exchange);
		});
	}

	public static class Config {

	}
}
