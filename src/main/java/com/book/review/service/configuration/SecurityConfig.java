package com.book.review.service.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.book.review.service.filter.JwtAuthFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	private final JwtAuthFilter jwtAuthFilter;

	public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
		this.jwtAuthFilter = jwtAuthFilter;
	}
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
		httpSecurity.csrf(csrf->csrf.disable())
		.authorizeHttpRequests(auth-> auth
			.requestMatchers("/h2-console/**").permitAll()
			.requestMatchers(HttpMethod.POST, "/api/login").permitAll()
			.requestMatchers(HttpMethod.GET, "/api/books/**").permitAll()
			.requestMatchers(HttpMethod.POST, "/api/books").hasRole("ADMIN")
			.requestMatchers(HttpMethod.DELETE, "/api/books/**").hasRole("ADMIN")
			.requestMatchers(HttpMethod.POST, "/api/books/*/reviews").hasRole("READER")
			.requestMatchers(HttpMethod.GET, "/api/books/*/reviews").permitAll()
			.anyRequest().authenticated()
		).headers(headers -> headers
	            .frameOptions(frame -> frame.disable())
        )
		.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
		return httpSecurity.build();
	}

}
