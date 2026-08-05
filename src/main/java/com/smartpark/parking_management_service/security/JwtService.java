package com.smartpark.parking_management_service.security;

import java.util.Date;
import io.jsonwebtoken.Jwts;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Service;

import com.smartpark.parking_management_service.config.JwtProperties;

@Service
public class JwtService {
	
	private final JwtProperties jwtProperties;

	public JwtService(JwtProperties jwtProperties) {
	    this.jwtProperties = jwtProperties;
	}
	
	private SecretKey getSigningKey() {

	    return Keys.hmacShaKeyFor(
	            jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8)
	    );

	}
	
	public String generateToken(String username) {

	    Date now = new Date();

	    Date expiration = new Date(
	            now.getTime() + jwtProperties.getExpiration());

	    return Jwts.builder()
	            .subject(username)
	            .issuedAt(now)
	            .expiration(expiration)
	            .signWith(getSigningKey())
	            .compact();

	}
	
	public String extractUsername(String token) {

	    return extractAllClaims(token)
	            .getSubject();

	}
	
	public Date extractExpiration(String token) {

	    return extractAllClaims(token)
	            .getExpiration();

	}
	
	public boolean isTokenExpired(String token) {

	    return extractExpiration(token)
	            .before(new Date());

	}
	
	public boolean isTokenValid(String token, String username) {

	    return username.equals(extractUsername(token))
	            && !isTokenExpired(token);

	}
	
	private Claims extractAllClaims(String token) {

	    return Jwts.parser()
	            .verifyWith(getSigningKey())
	            .build()
	            .parseSignedClaims(token)
	            .getPayload();

	}
	
	
	
}
