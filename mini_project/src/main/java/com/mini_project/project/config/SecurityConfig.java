package com.mini_project.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.mini_project.project.jwt.AuthenticationFilter;

import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	private final AuthenticationFilter authenticationFilter;
	
	@Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
    	return authConfig.getAuthenticationManager();
    }
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http
			.csrf(csrf -> csrf.disable())
			.formLogin(formLogin -> formLogin.disable())
			.headers(headers -> headers.frameOptions(frame -> frame.disable()))
			.sessionManagement(
					(sessionManagement) -> sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS) // 세션 정택 (사용하지 않ㅇㅁ)
					)
			.authorizeHttpRequests(auth -> auth
					.dispatcherTypeMatchers(
						    DispatcherType.FORWARD,
						    DispatcherType.INCLUDE,
						    DispatcherType.ERROR
						).permitAll()
					.requestMatchers(
						    "/",
						    "/favicon.ico",
						    "/css/**",
						    "/js/**",
						    "/image/**",
						    "/prd_images/**",
						    "/member/loginForm",
						    "/member/joinForm",
						    "/product/mood",
						    "/product/list",
						    "/product/detail/**"
						).permitAll()
					.requestMatchers("/member/authCheck").permitAll()
					.requestMatchers(HttpMethod.GET, "/product/search").permitAll()
			        .requestMatchers(HttpMethod.POST, "/member/login").permitAll()
			        .requestMatchers(HttpMethod.POST, "/member/join").permitAll()
			        .requestMatchers(HttpMethod.GET, "/member/idCheck").permitAll()
			        .requestMatchers("/admin/**").hasRole("ADMIN")
			        .anyRequest().authenticated()
			)
			.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class); // 지정된 필터 이전에 커스텀 필더 추가-아이디 비밀번호 인증은 앞에서 인증되면 배제됨
		
		return http.build();
			
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
