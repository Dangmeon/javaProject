package com.mini_project.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mini_project.project.entity.Member;

public interface MemberRepository extends JpaRepository<Member, String>{

}
