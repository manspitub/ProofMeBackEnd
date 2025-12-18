package com.proofme.manspitub.ProofMeProject.dto;

import java.time.LocalTime;
import java.util.Date;

import com.proofme.manspitub.ProofMeProject.enums.HabitFrequency;
import com.proofme.manspitub.ProofMeProject.enums.HabitType;

public class HabitResponseDto {

	private String title;
	private HabitType type;
	private HabitFrequency frequency;
	private Boolean remindersEnabled;
	private LocalTime reminderTime;
	private String userCreator;

	public HabitResponseDto() {
		super();
	}

	public HabitResponseDto(String title, HabitType type, HabitFrequency frequency, Boolean remindersEnabled,
			LocalTime reminderTime, String userCreator) {
		super();
		this.title = title;
		this.type = type;
		this.frequency = frequency;
		this.remindersEnabled = remindersEnabled;
		this.reminderTime = reminderTime;
		this.userCreator = userCreator;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public HabitType getType() {
		return type;
	}

	public void setType(HabitType type) {
		this.type = type;
	}

	public HabitFrequency getFrequency() {
		return frequency;
	}

	public void setFrequency(HabitFrequency frequency) {
		this.frequency = frequency;
	}

	public Boolean getRemindersEnabled() {
		return remindersEnabled;
	}

	public void setRemindersEnabled(Boolean remindersEnabled) {
		this.remindersEnabled = remindersEnabled;
	}

	public LocalTime getReminderTime() {
		return reminderTime;
	}

	public void setReminderTime(LocalTime reminderTime) {
		this.reminderTime = reminderTime;
	}

	public String getUserCreator() {
		return userCreator;
	}

	public void setUserCreator(String userCreator) {
		this.userCreator = userCreator;
	}

}
