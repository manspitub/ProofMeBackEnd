package com.proofme.manspitub.ProofMeProject.service;

import com.proofme.manspitub.ProofMeProject.dto.CreateHabitDto;
import com.proofme.manspitub.ProofMeProject.dto.HabitResponseDto;
import com.proofme.manspitub.ProofMeProject.model.User;

public interface HabitService {
	
	HabitResponseDto createHabit(CreateHabitDto dto, String userEmail);

}
