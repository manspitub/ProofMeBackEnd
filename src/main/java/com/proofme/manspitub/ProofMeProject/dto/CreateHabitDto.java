package com.proofme.manspitub.ProofMeProject.dto;

import java.time.LocalTime;
import java.util.Date;

import com.proofme.manspitub.ProofMeProject.enums.HabitFrequency;
import com.proofme.manspitub.ProofMeProject.enums.HabitType;
import com.proofme.manspitub.ProofMeProject.validation.EnumValidator;

public class CreateHabitDto {

	private String title;
	
    @EnumValidator(enumClass = HabitType.class)
	private String type;
    
    @EnumValidator(enumClass = HabitFrequency.class)
	private String frequency;

	private Boolean remindersEnabled;

	private LocalTime reminderTime;

	public CreateHabitDto() {
		super();
	}

	public CreateHabitDto(String title, String type, String frequency, Boolean remindersEnabled, LocalTime reminderTime) {
		super();
		this.title = title;
		this.type = type;
		this.frequency = frequency;
		this.remindersEnabled = remindersEnabled;
		this.reminderTime = reminderTime;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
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

}
