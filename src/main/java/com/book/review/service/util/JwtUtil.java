package com.book.review.service.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private static final String jwtSecretKey = "Z3VhcmRpYW4tc2VjdXJlLXNlY3JldC1rZXktZm9yLWp3dC1zaGEyNTY=";

	public static String generateToken(String userName, String role) {
		Key key = Keys.hmacShaKeyFor(jwtSecretKey.getBytes());
		return Jwts.builder().subject(userName).claim("role", role).signWith(key).compact();
	}

	public static Claims getClaims(String token) {
		SecretKey key = Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
		return Jwts.parser().verifyWith(key)
		.build()
		.parseSignedClaims(token)
		.getPayload();

	}

}
