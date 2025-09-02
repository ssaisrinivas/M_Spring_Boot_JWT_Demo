package com.sai.springboot.model;

import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JWTImpl {
	
	String secret = "saisrinivas1234saisrinivas1234saisrinivas1234";
	
	// Token Generation
	
	public String generateToken(UserLogin userLogin) {
		
		// Generate token using user information and token information
		
		return	Jwts
		.builder()
		.subject(userLogin.getUsername())
		.subject(userLogin.getPassword())
		.issuer("sai srinivas")
		.issuedAt(new Date(System.currentTimeMillis()))
		.expiration(new Date(System.currentTimeMillis()+60000))
		.signWith(Keys.hmacShaKeyFor(secret.getBytes()))
		.compact();				
		 
	}
	
	
	//Token Validation
	
	public boolean isValidToken(String token) {
		
		boolean val=false;
		 try {
			Jwts
			.parser()
			.verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
			.build()
			.parseSignedClaims(token);
			val=true;
			return val;
			
		 } catch (Exception e) {
			throw e;
		 }
		  
		
	}
	

}
