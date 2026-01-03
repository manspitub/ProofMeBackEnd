package com.proofme.manspitub.ProofMeProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proofme.manspitub.ProofMeProject.dto.ApiResponse;
import com.proofme.manspitub.ProofMeProject.dto.AssignSupporterDto;
import com.proofme.manspitub.ProofMeProject.dto.CreateHabitDto;
import com.proofme.manspitub.ProofMeProject.dto.HabitResponseDto;
import com.proofme.manspitub.ProofMeProject.model.Proof;
import com.proofme.manspitub.ProofMeProject.model.User;
import com.proofme.manspitub.ProofMeProject.service.HabitService;
import com.proofme.manspitub.ProofMeProject.service.SupporterAssignmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/habit")
public class HabitController {

	@Autowired
	private HabitService habitService;
	
	@Autowired
	private SupporterAssignmentService supporterAssignmentService;

	@PostMapping
	public ResponseEntity<ApiResponse<?>> createHabit(@Valid @RequestBody CreateHabitDto dto,
			Authentication authentication) throws Exception {

		String currentUserEmail = (String) authentication.getPrincipal();

		HabitResponseDto responseDto = habitService.createHabit(dto, currentUserEmail);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>("SUCCESS", "Hábito creado correctamente", responseDto));
	}

	@PostMapping("/{habitId}/assign-supporter")
	public ResponseEntity<ApiResponse<?>> assignSupporter(@PathVariable Long habitId,
			@RequestBody AssignSupporterDto dto, Authentication authentication) {

		String userEmail = (String) authentication.getPrincipal();

		supporterAssignmentService.assignSupporterToHabit(habitId, dto.getSupporterEmail(), userEmail);

		return ResponseEntity.ok(new ApiResponse<>("SUCCESS", "Supporter asignado correctamente", null));
	}

}
