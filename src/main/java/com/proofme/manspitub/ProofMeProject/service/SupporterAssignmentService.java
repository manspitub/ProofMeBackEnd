package com.proofme.manspitub.ProofMeProject.service;

public interface SupporterAssignmentService {

	void assignSupporterToHabit(Long habitId, String supporterEmail, String currentUserEmail);

}
