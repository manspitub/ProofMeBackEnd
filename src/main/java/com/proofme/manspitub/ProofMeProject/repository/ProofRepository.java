package com.proofme.manspitub.ProofMeProject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.proofme.manspitub.ProofMeProject.enums.ProofStatus;
import com.proofme.manspitub.ProofMeProject.model.Proof;

public interface ProofRepository extends JpaRepository<Proof, Long> {

	List<Proof> findByHabit_User_EmailOrderByUploadDateDesc(String email);

	@Query("""
			    SELECT p FROM Proof p
			    JOIN SupporterAssignment sa ON sa.habit.id = p.habit.id
			    WHERE sa.supporter.email = :supporterEmail
			    AND p.status = 'PENDING'
			    ORDER BY p.uploadDate DESC
			""")
	List<Proof> findPendingProofsForSupporter(String supporterEmail);

}
