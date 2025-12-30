package com.proofme.manspitub.ProofMeProject.service.impl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.proofme.manspitub.ProofMeProject.dto.CreateTextProofDto;
import com.proofme.manspitub.ProofMeProject.dto.ProofResponseDto;
import com.proofme.manspitub.ProofMeProject.enums.ProofStatus;
import com.proofme.manspitub.ProofMeProject.enums.ProofType;
import com.proofme.manspitub.ProofMeProject.exception.InvalidProofException;
import com.proofme.manspitub.ProofMeProject.exception.ResourceNotFoundException;
import com.proofme.manspitub.ProofMeProject.model.Habit;
import com.proofme.manspitub.ProofMeProject.model.Proof;
import com.proofme.manspitub.ProofMeProject.model.User;
import com.proofme.manspitub.ProofMeProject.repository.HabitRepository;
import com.proofme.manspitub.ProofMeProject.repository.ProofRepository;
import com.proofme.manspitub.ProofMeProject.repository.UserRepository;
import com.proofme.manspitub.ProofMeProject.service.FileStorageService;
import com.proofme.manspitub.ProofMeProject.service.ProofService;

@Service
@Primary
public class ProofServiceImpl implements ProofService {

	@Autowired
	private ProofRepository proofRepository;

	@Autowired
	private HabitRepository habitRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private FileStorageService fileStorageService;

	// ------------------------------
	// ARCHIVO
	// ------------------------------
	@Override
	public Proof uploadFileProof(Long habitId, String type, MultipartFile file, String userEmail) {

		if (file == null || file.isEmpty()) {
			throw new InvalidProofException("El archivo no puede estar vacío");
		}

		if (type != ProofType.PHOTO.toString() && type != ProofType.VIDEO.toString()) {
			throw new InvalidProofException("Tipo de prueba no válido para archivo");
		}

		User user = getAuthenticatedUser(userEmail);
		Habit habit = getHabitOwnedByUser(habitId, user);

		String fileUrl = fileStorageService.store(file);

		Proof proof = new Proof();
		proof.setHabit(habit);
		proof.setType(ProofType.valueOf(type));
		proof.setEvidenceUrl(fileUrl);
		proof.setStatus(ProofStatus.PENDING);

		return proofRepository.save(proof);
	}

	// TEXTO
	// ------------------------------
	@Override
	public Proof uploadTextProof(CreateTextProofDto dto, String userEmail) {

		User user = getAuthenticatedUser(userEmail);
		Habit habit = getHabitOwnedByUser(dto.getHabitId(), user);

		Proof proof = new Proof();
		proof.setHabit(habit);
		proof.setType(ProofType.TEXT);
		proof.setEvidenceUrl(dto.getText());
		proof.setStatus(ProofStatus.PENDING);
		proof.setScore(null);

		return proofRepository.save(proof);
	}

	private String saveFile(MultipartFile file, Long habitId) {
		try {
			String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
			Path uploadPath = Paths.get("uploads/proofs/habit-" + habitId);

			Files.createDirectories(uploadPath);
			Path filePath = uploadPath.resolve(filename);

			Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

			return filePath.toString();

		} catch (Exception e) {
			throw new RuntimeException("Error al guardar la prueba", e);
		}
	}

	private void validateFile(MultipartFile file) {
		if (file == null || file.isEmpty()) {
			throw new InvalidProofException("Debes adjuntar una prueba válida");
		}

		if (file.getSize() > 10 * 1024 * 1024) {
			throw new InvalidProofException("El archivo no puede superar los 10MB");
		}
	}

	private User getAuthenticatedUser(String email) {
		return userRepository.findFirstByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
	}

	private Habit getHabitOwnedByUser(Long habitId, User user) {
		Habit habit = habitRepository.findById(habitId)
				.orElseThrow(() -> new ResourceNotFoundException("Hábito no encontrado"));

		if (!habit.getUser().getId().equals(user.getId())) {
			throw new AccessDeniedException("No puedes subir pruebas a hábitos que no son tuyos");
		}

		return habit;
	}

	// Transformamos la entidad Proof a un Dto con los datos que queremos mostrar
	public ProofResponseDto toDto(Proof proof) {
		if (proof == null) {
			return null;
		}

		ProofResponseDto dto = new ProofResponseDto();

		dto.setUploadDate(proof.getUploadDate());
		dto.setType(proof.getType().name());
		dto.setStatus(proof.getStatus().name());
		dto.setEvidenceUrl(proof.getEvidenceUrl());
		dto.setScore(proof.getScore());

		if (proof.getHabit() != null) {
			dto.setHabitId(proof.getHabit().getId());
			dto.setHabitName(proof.getHabit().getName());
		}

		if (proof.getValidatedBy() != null) {
			dto.setValidatedBy(proof.getValidatedBy().getEmail());
		}

		return dto;
	}
}
