package com.proofme.manspitub.ProofMeProject.service.impl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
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
import com.proofme.manspitub.ProofMeProject.enums.Role;
import com.proofme.manspitub.ProofMeProject.exception.InvalidProofException;
import com.proofme.manspitub.ProofMeProject.exception.ResourceNotFoundException;
import com.proofme.manspitub.ProofMeProject.exception.SupporterLimitExceededException;
import com.proofme.manspitub.ProofMeProject.model.Habit;
import com.proofme.manspitub.ProofMeProject.model.Proof;
import com.proofme.manspitub.ProofMeProject.model.User;
import com.proofme.manspitub.ProofMeProject.repository.HabitRepository;
import com.proofme.manspitub.ProofMeProject.repository.ProofRepository;
import com.proofme.manspitub.ProofMeProject.repository.UserRepository;
import com.proofme.manspitub.ProofMeProject.service.FileStorageService;
import com.proofme.manspitub.ProofMeProject.service.ProofService;
import com.proofme.manspitub.ProofMeProject.validation.EnumValidator;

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

		// Solo PHOTO o VIDEO admiten archivo
		if (!type.equals(ProofType.PHOTO.toString()) && !type.equals(ProofType.VIDEO.toString())) {
			throw new InvalidProofException("Solo PHOTO o VIDEO admiten archivos");
		}

		User user = getAuthenticatedUser(userEmail);
		Habit habit = getHabitOwnedByUser(habitId, user);

		String fileUrl = fileStorageService.store(file, type);

		Proof proof = new Proof();
		proof.setCreatedBy(user);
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
		proof.setTextEvidence(dto.getText());
		proof.setStatus(ProofStatus.PENDING);
		proof.setCreatedBy(user);
		proof.setScore(null);

		return proofRepository.save(proof);
	}

	@Override
	public List<Proof> getMyProofs(String userEmail) {

		User user = userRepository.findFirstByEmail(userEmail)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

		if (!Role.USER.equals(user.getRole())) {
			throw new AccessDeniedException("Solo los usuarios pueden consultar sus pruebas");
		}

		List<Proof> proofs = proofRepository.findByHabit_User_EmailOrderByUploadDateDesc(userEmail);

		if (proofs.isEmpty()) {
			throw new ResourceNotFoundException("No tienes pruebas subidas todavía");
		}

		return proofs;
	}

	@Override
	public List<Proof> getPendingProofsToValidate(String supporterEmail) {

		User supporter = userRepository.findFirstByEmail(supporterEmail)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

		if (!Role.SUPPORTER.equals(supporter.getRole())) {
			throw new AccessDeniedException("Solo los supporters pueden validar pruebas");
		}

		List<Proof> proofs = proofRepository.findPendingProofsForSupporter(supporterEmail);

		return proofs;
	}

//	@Override
//	public Proof assignSupporter(Long proofId, String userEmail, String supporterEmail) {
//
//		Proof proof = proofRepository.findById(proofId)
//				.orElseThrow(() -> new ResourceNotFoundException("Prueba no encontrada"));
//
//		// ️Comprobar que la prueba pertenece al usuario
//		if (!proof.getHabit().getUser().getEmail().equals(userEmail)) {
//			throw new AccessDeniedException("No puedes asignar supporter a una prueba que no es tuya");
//		}
//
//		// Estado válido
//		if (!ProofStatus.PENDING.equals(proof.getStatus())) {
//			throw new IllegalStateException("Solo se pueden asignar supporters a pruebas pendientes");
//		}
//
//		// Obtener supporter
//		User supporter = userRepository.findFirstByEmail(supporterEmail)
//				.orElseThrow(() -> new UsernameNotFoundException("Supporter no encontrado"));
//
//		if (!Role.SUPPORTER.equals(supporter.getRole())) {
//			throw new AccessDeniedException("El usuario seleccionado no es supporter");
//		}
//
//		// Límite de pruebas activas
//		Long activeProofs = proofRepository.countByValidatedBy_EmailAndStatus(supporterEmail, ProofStatus.PENDING);
//
//		if (activeProofs >= 5) {
//			throw new SupporterLimitExceededException("Este supporter ya tiene el máximo de 5 pruebas asignadas");
//		}
//
//		// Asignar
////		proof.setValidatedBy(supporter);
//		return proofRepository.save(proof);
//	}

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
		dto.setId(proof.getId());
		dto.setUploadDate(proof.getUploadDate());
		dto.setType(proof.getType().name());
		dto.setStatus(proof.getStatus().name());
		dto.setEvidenceUrl(proof.getEvidenceUrl());
		dto.setScore(proof.getScore());

		if (proof.getHabit() != null) {
			dto.setHabitId(proof.getHabit().getId());
			dto.setHabitName(proof.getHabit().getName());
		}

//		if (proof.getValidatedBy() != null) {
//			dto.setValidatedBy(proof.getValidatedBy().getEmail());
//		}

		return dto;
	}

}
