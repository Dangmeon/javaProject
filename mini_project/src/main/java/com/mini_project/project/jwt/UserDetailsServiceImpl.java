
package com.mini_project.project.jwt;

import java.util.Optional;

import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mini_project.project.entity.Member;
import com.mini_project.project.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService{

	private final MemberRepository memberRepository;
	
	public UserDetails loadUserByUsername(String memId) throws UsernameNotFoundException{
		
		Optional<Member> member = memberRepository.findById(memId);
		UserBuilder builder = null;
		
		if(member.isPresent()) {
			Member currentUser = member.get();
			builder = org.springframework.security.core.userdetails.User.withUsername(memId);
			builder.password(currentUser.getMemPwd());
			builder.roles(currentUser.getMemRole());
			
			System.out.println("memId = " + currentUser.getMemId());
			System.out.println("memRole = " + currentUser.getMemRole());
		}else {
			throw new UsernameNotFoundException("User not found");
		}
		
		return builder.build();
	}
}
