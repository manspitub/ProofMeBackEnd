package com.proofme.manspitub.ProofMeProject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proofme.manspitub.ProofMeProject.model.SupporterAssignment;
import com.proofme.manspitub.ProofMeProject.model.SupporterAssignmentPK;

public interface SupporterAssignmentRepository extends JpaRepository<SupporterAssignment, SupporterAssignmentPK> {

	Long countBySupporter_Email(String email);

	boolean existsByHabit_IdAndSupporter_Email(Long habitId, String email);

	Optional<SupporterAssignment> findByHabit_Id(Long habitId);

}
