package com.proofme.manspitub.ProofMeProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.proofme.manspitub.ProofMeProject.dto.ApiResponse;
import com.proofme.manspitub.ProofMeProject.dto.CreateFileProofDto;
import com.proofme.manspitub.ProofMeProject.dto.CreateTextProofDto;
import com.proofme.manspitub.ProofMeProject.dto.ProofResponseDto;
import com.proofme.manspitub.ProofMeProject.enums.ProofType;
import com.proofme.manspitub.ProofMeProject.model.Proof;
import com.proofme.manspitub.ProofMeProject.service.ProofService;
import com.proofme.manspitub.ProofMeProject.validation.EnumValidator;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/proof")
public class ProofController {

	@Autowired
	private ProofService proofService;

	// -----------------------------
	// Subir prueba con archivo
	// -----------------------------
	@PostMapping("/file")
	public ResponseEntity<ApiResponse<?>> uploadFileProof(@RequestParam("habitId") Long habitId,
			@RequestParam("file") MultipartFile file, @Valid @ModelAttribute CreateFileProofDto dto,
			Authentication authentication) {

		String userEmail = (String) authentication.getPrincipal();

		Proof response = proofService.uploadFileProof(habitId, dto.getType(), file, userEmail);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>("SUCCESS", "Prueba subida correctamente", proofService.toDto(response)));
	}

	// -----------------------------
	// Subir prueba en texto
	// -----------------------------
	@PostMapping("/text")
	public ResponseEntity<ApiResponse<?>> uploadTextProof(@Valid @RequestBody CreateTextProofDto dto,
			Authentication authentication) {

		String userEmail = (String) authentication.getPrincipal();

		Proof response = proofService.uploadTextProof(dto, userEmail);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>("SUCCESS", "Prueba subida correctamente", proofService.toDto(response)));
	}

	// -----------------------------
	// ️ Ver mis pruebas
	// -----------------------------
	@GetMapping("/my")
	public ResponseEntity<ApiResponse<?>> getMyProofs(Authentication authentication) {

		String userEmail = (String) authentication.getPrincipal();

		List<ProofResponseDto> proofs = proofService.getMyProofs(userEmail).stream().map(t -> proofService.toDto(t))
				.toList();

		return ResponseEntity.ok(new ApiResponse<>("SUCCESS", "Listado de pruebas del usuario", proofs));
	}

	@GetMapping("/to-validate")
	public ResponseEntity<ApiResponse<?>> getProofsToValidate(Authentication authentication) {

		String email = (String) authentication.getPrincipal();

		List<ProofResponseDto> proofs = proofService.getPendingProofsToValidate(email).stream().map(t -> proofService.toDto(t))
				.toList();

		return ResponseEntity.ok(new ApiResponse<>("SUCCESS", "Pruebas pendientes de validar", proofs));
	}

	

}
