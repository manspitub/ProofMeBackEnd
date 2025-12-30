package com.proofme.manspitub.ProofMeProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.proofme.manspitub.ProofMeProject.dto.ApiResponse;
import com.proofme.manspitub.ProofMeProject.dto.CreateTextProofDto;
import com.proofme.manspitub.ProofMeProject.dto.ProofResponseDto;
import com.proofme.manspitub.ProofMeProject.model.Proof;
import com.proofme.manspitub.ProofMeProject.service.ProofService;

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
			@RequestParam("file") MultipartFile file, @RequestParam("type") String type,
			Authentication authentication) {

		String userEmail = (String) authentication.getPrincipal();

		Proof response = proofService.uploadFileProof(habitId, type, file, userEmail);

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

		return ResponseEntity.ok(new ApiResponse<>("SUCCESS", "Listado de pruebas del usuario",
				proofService.getProofsByUser(userEmail)));
	}
}
