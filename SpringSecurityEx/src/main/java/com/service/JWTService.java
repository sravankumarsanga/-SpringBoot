package com.service;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {
	
	private String   secretKey ="";
	
	public JWTService()
	{
		try {
			KeyGenerator keyGen =KeyGenerator.getInstance("HmacSHA256");
			SecretKey sk =keyGen.generateKey();
			secretKey =Base64.getEncoder().encodeToString(sk.getEncoded());
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
	       throw  new RuntimeException(e);
		}
	}
	
	public String getToken(String username)
	{
	   Map <String ,Object> claims = new HashMap<String, Object>();
	   return Jwts.builder()
			   .claims()
			   .add(claims)
			   .subject(username)
			   .issuedAt(new Date(System.currentTimeMillis()))
			   .expiration(new Date(System.currentTimeMillis()+1000*60*30))
			   .and()
			   .signWith(getkey())
			   .compact();
	
	}

	private SecretKey getkey() {
		byte [] keybytes = Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(keybytes);
	}

	public String extracttheUsername(String token) {
		return extratClaim(token,Claims::getSubject);
	}

	private <T>  T extratClaim(String token, Function<Claims,T>claimResolver) {
		final Claims  claims =extractAllClaims(token);
		return claimResolver.apply(claims);
	}

	private Claims extractAllClaims(String token) {
		return
				Jwts.parser()
				.verifyWith(getkey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}

	public boolean validateToken(String token, UserDetails userDetails) {
		final String userName = extracttheUsername(token);
		return (userName.equals(userDetails.getUsername())&& !isTokenExpired(token));
	}

	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	private Date extractExpiration(String token) {
		return extratClaim(token,Claims::getExpiration);
	}

	
	

}
