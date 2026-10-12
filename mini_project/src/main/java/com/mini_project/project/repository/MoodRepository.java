package com.mini_project.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mini_project.project.entity.Mood;

public interface MoodRepository extends JpaRepository<Mood, String> {

	List<Mood> findByNoteName(String noteName);
}
