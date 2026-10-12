package com.mini_project.project.jwt;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class JWTService {
	
	static final long EXPIRATIONTIME = 86400000;
	static final String PREFIX = "Bearer ";

	@Value("${jwt.secret}")
	private String secret;

	public Key getKey() {
		return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
	}
	
	// jwt 토큰 생성
	public String getToken(String userName) {
		String token = Jwts.builder()
				.setSubject(userName)
				.setExpiration(new Date(System.currentTimeMillis() + EXPIRATIONTIME)) // date 객체로 변환해서 전달
				.signWith(getKey()) // 인증키로 서명
				.compact();
		
		System.out.println(token);
		return token;
	}
	
	public String getAuthUser(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
	}
}
