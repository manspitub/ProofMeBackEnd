package com.proofme.manspitub.ProofMeProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proofme.manspitub.ProofMeProject.model.Habit;

public interface HabitRepository extends JpaRepository<Habit, Long> {
	
	

}
