package com.book.review.service.filter;

import java.io.IOException;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.book.review.service.util.JwtUtil;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter{
	
	private static final Logger logger = LogManager.getLogger(JwtAuthFilter.class);
	

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String path = request.getRequestURI();

	    if (path.equals("/api/login") || path.startsWith("/h2-console")) {
	    	logger.debug("Skipping JWT authentication for path: {}", path);
	        filterChain.doFilter(request, response);
	        return;
	    }
		
		String authHeader = request.getHeader("Authorization");
		logger.debug("Processing request for path: {}, Authorization header present: {}", path, authHeader != null);
		
		if(authHeader!=null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);
			try {
				Claims claims = JwtUtil.getClaims(token);
				String userName = claims.getSubject();
				String role = claims.get("role", String.class);
				List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));
	            Authentication auth = new UsernamePasswordAuthenticationToken(userName, null, authorities);
	            SecurityContextHolder.getContext().setAuthentication(auth);
	            logger.info("JWT authentication successful for user: {} with role: {}", userName, role);
			} catch (Exception e) {
				logger.error("JWT authentication failed: {}", e.getMessage());
				response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			}
		} else {
			logger.warn("No valid Authorization header found for path: {}", path);
		}
		filterChain.doFilter(request, response);
		
	}
	

}
