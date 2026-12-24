package com.mini_project.project.jwt;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthenticationFilter extends OncePerRequestFilter {

	private final JWTService jwtService;
	private final UserDetailsServiceImpl userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

		String token = null;

		Cookie[] cookies = request.getCookies();

		if (cookies != null) {
			for (Cookie cookie : cookies) {

				if ("token".equals(cookie.getName())) {
					token = cookie.getValue();
					break;
				}
			}
		}

		if (token != null) {

			String user = jwtService.getAuthUser(token);
			
			System.out.println("user = " + user);

			UserDetails userDetails = userDetailsService.loadUserByUsername(user);

			Authentication authentication = new UsernamePasswordAuthenticationToken(userDetails, null,
					userDetails.getAuthorities());

			SecurityContextHolder.getContext().setAuthentication(authentication);
		}

		filterChain.doFilter(request, response);
	}
	

//	@Override
//	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//			throws ServletException, IOException {
//		
//		String jwt = request.getHeader(HttpHeaders.AUTHORIZATION);
//		
//		System.out.println("Authorization = " + jwt);
//		
//		if(jwt != null && jwt.startsWith("Bearer ")) {
//			
//			String token = jwt.substring(7);
//			
//			String user = jwtService.getAuthUser(token);
//			System.out.println(user);
//			
//			UserDetails userDetails =
//					userDetailsService.loadUserByUsername(user);
//			
//			Authentication authentication = new UsernamePasswordAuthenticationToken(user, null,
//					userDetails.getAuthorities());
//			
//			SecurityContextHolder.getContext().setAuthentication(authentication);
//		}
//		filterChain.doFilter(request, response);
//		
//	}

}
