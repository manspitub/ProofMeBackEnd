package com.proofme.manspitub.ProofMeProject.dto;

public class CreateTextProofDto {
	private Long habitId;
	private String text;

	public CreateTextProofDto() {
		super();
	}

	public CreateTextProofDto(Long habitId, String text) {
		super();
		this.habitId = habitId;
		this.text = text;
	}

	public Long getHabitId() {
		return habitId;
	}

	public void setHabitId(Long habitId) {
		this.habitId = habitId;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

}