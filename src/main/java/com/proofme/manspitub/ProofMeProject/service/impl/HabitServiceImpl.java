package com.proofme.manspitub.ProofMeProject.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.proofme.manspitub.ProofMeProject.dto.CreateHabitDto;
import com.proofme.manspitub.ProofMeProject.dto.HabitResponseDto;
import com.proofme.manspitub.ProofMeProject.enums.HabitFrequency;
import com.proofme.manspitub.ProofMeProject.enums.HabitType;
import com.proofme.manspitub.ProofMeProject.enums.Role;
import com.proofme.manspitub.ProofMeProject.exception.InvalidHabitConfigurationException;
import com.proofme.manspitub.ProofMeProject.model.Habit;
import com.proofme.manspitub.ProofMeProject.model.User;
import com.proofme.manspitub.ProofMeProject.repository.HabitRepository;
import com.proofme.manspitub.ProofMeProject.repository.UserRepository;
import com.proofme.manspitub.ProofMeProject.service.HabitService;

@Service
@Primary
public class HabitServiceImpl implements HabitService {

	@Autowired
	private HabitRepository habitRepository;

	@Autowired
	private UserRepository userRepository;

	@Override
	public HabitResponseDto createHabit(CreateHabitDto dto, String userEmail) {
		User creator = userRepository.findFirstByEmail(userEmail)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

		// 1️⃣ Validación de recordatorios
		validateUser(creator);
		validateReminders(dto);

		Habit habit = new Habit();

		habit.setName(dto.getTitle());
		habit.setType(HabitType.valueOf(dto.getType().toUpperCase()));
		habit.setFrequency(HabitFrequency.valueOf(dto.getFrequency().toUpperCase()));

		habit.setRemindersEnabled(dto.getRemindersEnabled());
		habit.setReminderTime(dto.getReminderTime());
		habit.setUser(creator);

		Habit saved = habitRepository.save(habit);

		// 4️⃣ Mapear a DTO de respuesta
		return new HabitResponseDto(saved.getName(), saved.getType(), saved.getFrequency(), saved.getRemindersEnabled(),
				saved.getReminderTime(), creator.getName());
	}

	private void validateReminders(CreateHabitDto dto) {
		if (Boolean.TRUE.equals(dto.getRemindersEnabled()) && dto.getReminderTime() == null) {
			throw new InvalidHabitConfigurationException("Si activas los recordatorios debes indicar una hora");
		} else if (dto.getReminderTime() != null && Boolean.FALSE.equals((dto.getRemindersEnabled()))) {
			throw new InvalidHabitConfigurationException("Si indicas una hora no puedes activar los recordatorioss");
		}
	}

	private void validateUser(User user) {
		if (user == null) {
			throw new AccessDeniedException("Debes estar autenticado para crear un hábito");
		}

		if (!Role.USER.equals(user.getRole())) {
			throw new AccessDeniedException("Solo los usuarios pueden crear hábitos");
		}
	}

}
