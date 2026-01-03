package com.proofme.manspitub.ProofMeProject.dto;

import com.proofme.manspitub.ProofMeProject.enums.ProofType;
import com.proofme.manspitub.ProofMeProject.validation.EnumValidator;

import jakarta.validation.constraints.NotNull;

public class CreateFileProofDto {

	@NotNull(message = "El tipo de prueba es obligatorio")
	@EnumValidator(enumClass = ProofType.class)
	private String type;

	public CreateFileProofDto(@NotNull(message = "El tipo de prueba es obligatorio") String type) {
		super();
		this.type = type;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
