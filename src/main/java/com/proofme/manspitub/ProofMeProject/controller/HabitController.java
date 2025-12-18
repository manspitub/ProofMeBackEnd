package com.proofme.manspitub.ProofMeProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proofme.manspitub.ProofMeProject.dto.ApiResponse;
import com.proofme.manspitub.ProofMeProject.dto.CreateHabitDto;
import com.proofme.manspitub.ProofMeProject.dto.HabitResponseDto;
import com.proofme.manspitub.ProofMeProject.model.User;
import com.proofme.manspitub.ProofMeProject.service.HabitService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/habit")
public class HabitController {
	
	@Autowired
	private HabitService habitService;
	
	@PostMapping
	public ResponseEntity<ApiResponse<?>> createHabit(
	        @Valid @RequestBody CreateHabitDto dto,
	        Authentication authentication) throws Exception {

	    String currentUserEmail = (String) authentication.getPrincipal();
	    
	    HabitResponseDto responseDto = habitService.createHabit(dto, currentUserEmail);
	    
	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(new ApiResponse<>(
	                    "SUCCESS",
	                    "Hábito creado correctamente",
	                    responseDto
	            ));
	}

	
}
