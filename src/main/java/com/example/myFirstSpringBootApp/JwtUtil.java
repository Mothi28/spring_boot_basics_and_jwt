package com.example.myFirstSpringBootApp;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String SECRET="dGhpcy1pcy1hLXZlcnktc2VjdXJlLTI1Ni1iaXQta2V5";
	private final long EXPIRE=1000 * 60 * 60;
	private final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
			//Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	
	
	public String generateToken(String userName) {
		return Jwts.builder()
					.setSubject(userName)
					.setIssuer("Mothi")
					.setIssuedAt(new Date(System.currentTimeMillis()))
					.setExpiration(new Date(System.currentTimeMillis()+EXPIRE))
					.signWith(SECRET_KEY, SignatureAlgorithm.HS256)
					.compact();
		
		
	}
	
	
	public boolean validateToken(String token) {		
		
		try {
			
			extractName(token);
			return true;

		}
		catch(JwtException exception) {
			return false;
		}
	}

	public String extractName(String token) {
		
		return Jwts.parserBuilder()
		.setSigningKey(SECRET_KEY)
		.build()
		.parseClaimsJws(token)
		.getBody()
		.getSubject();
	}

}
