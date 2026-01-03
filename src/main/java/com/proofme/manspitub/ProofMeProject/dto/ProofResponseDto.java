package com.proofme.manspitub.ProofMeProject.dto;

import java.util.Date;

public class ProofResponseDto {

	private Long id;
	private Long habitId;
	private String habitName;
	private String type;
	private String status;
	private String evidenceUrl;
	private String textEvidence;
	private Integer score;
	private Date uploadDate;
	private String validatedBy;

	public ProofResponseDto() {
		super();
	}

	public ProofResponseDto(Long id, Long habitId, String habitName, String type, String status, String evidenceUrl,
			String textEvidence, Integer score, Date uploadDate, String validatedBy) {
		super();
		this.id = id;
		this.habitId = habitId;
		this.habitName = habitName;
		this.type = type;
		this.status = status;
		this.evidenceUrl = evidenceUrl;
		this.textEvidence = textEvidence;
		this.score = score;
		this.uploadDate = uploadDate;
		this.validatedBy = validatedBy;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

	public Date getUploadDate() {
		return uploadDate;
	}

	public void setUploadDate(Date uploadDate) {
		this.uploadDate = uploadDate;
	}

	public Long getHabitId() {
		return habitId;
	}

	public void setHabitId(Long habitId) {
		this.habitId = habitId;
	}

	public String getHabitName() {
		return habitName;
	}

	public void setHabitName(String habitName) {
		this.habitName = habitName;
	}

	public String getEvidenceUrl() {
		return evidenceUrl;
	}

	public void setEvidenceUrl(String evidenceUrl) {
		this.evidenceUrl = evidenceUrl;
	}

	public String getTextEvidence() {
		return textEvidence;
	}

	public void setTextEvidence(String textEvidence) {
		this.textEvidence = textEvidence;
	}

	public String getValidatedBy() {
		return validatedBy;
	}

	public void setValidatedBy(String validatedBy) {
		this.validatedBy = validatedBy;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

}
