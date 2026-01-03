package com.proofme.manspitub.ProofMeProject.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.proofme.manspitub.ProofMeProject.dto.CreateTextProofDto;
import com.proofme.manspitub.ProofMeProject.dto.ProofResponseDto;
import com.proofme.manspitub.ProofMeProject.model.Proof;

public interface ProofService {

	public Proof uploadTextProof(CreateTextProofDto dto, String userEmail);

	public Proof uploadFileProof(Long habitId, String type, MultipartFile file, String userEmail);
	
	public ProofResponseDto toDto(Proof proof);
	
	List<Proof> getMyProofs(String userEmail);
	
    List<Proof> getPendingProofsToValidate(String supporterEmail);

	
//	public Proof assignSupporter(Long proofId, String userEmail, String supporterEmail);

}
