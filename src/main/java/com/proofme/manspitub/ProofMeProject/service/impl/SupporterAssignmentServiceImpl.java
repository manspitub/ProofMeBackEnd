package com.proofme.manspitub.ProofMeProject.service.impl;

import java.nio.file.attribute.UserPrincipalNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.proofme.manspitub.ProofMeProject.enums.Role;
import com.proofme.manspitub.ProofMeProject.exception.ResourceNotFoundException;
import com.proofme.manspitub.ProofMeProject.exception.SupporterLimitExceededException;
import com.proofme.manspitub.ProofMeProject.model.Habit;
import com.proofme.manspitub.ProofMeProject.model.SupporterAssignment;
import com.proofme.manspitub.ProofMeProject.model.User;
import com.proofme.manspitub.ProofMeProject.repository.HabitRepository;
import com.proofme.manspitub.ProofMeProject.repository.SupporterAssignmentRepository;
import com.proofme.manspitub.ProofMeProject.repository.UserRepository;
import com.proofme.manspitub.ProofMeProject.service.SupporterAssignmentService;

@Service
@Primary
public class SupporterAssignmentServiceImpl implements SupporterAssignmentService {
	@Autowired
	private HabitRepository habitRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private SupporterAssignmentRepository assignmentRepository;

	@Override
	public void assignSupporterToHabit(Long habitId, String supporterEmail, String currentUserEmail) {

		// Usuario autenticado
		User user = userRepository.findFirstByEmail(currentUserEmail)
				.orElseThrow(() -> new AccessDeniedException("Usuario no autenticado"));

		if (!Role.USER.equals(user.getRole())) {
			throw new AccessDeniedException("Solo los usuarios pueden asignar supporters");
		}

		// Hábito del usuario
		Habit habit = habitRepository.findById(habitId)
				.orElseThrow(() -> new ResourceNotFoundException("Hábito no encontrado"));

		if (!habit.getUser().getId().equals(user.getId())) {
			throw new AccessDeniedException("No eres propietario de este hábito");
		}

		// Supporter válido
		User supporter = userRepository.findFirstByEmail(supporterEmail)
				.orElseThrow(() -> new UsernameNotFoundException("Supporter no encontrado"));

		if (!Role.SUPPORTER.equals(supporter.getRole())) {
			throw new AccessDeniedException("El usuario no es SUPPORTER");
		}


		// Límite de hábitos
		Long assignedHabits = assignmentRepository.countBySupporter_Email(supporterEmail);

		if (assignedHabits >= 5) {
			throw new SupporterLimitExceededException("El supporter ya tiene el máximo de hábitos asignados");
		}

		// Crear asignación
		SupporterAssignment assignment = new SupporterAssignment();
		assignment.setHabit(habit);
		assignment.setUser(supporter);

		assignmentRepository.save(assignment);
	}
}
