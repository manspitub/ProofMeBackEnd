package com.proofme.manspitub.ProofMeProject.model;

import java.io.Serializable;
import java.util.Objects;

public class SupporterAssignmentPK implements Serializable{
	
	
	private static final long serialVersionUID = 1L;
	
	private Long habit; 
	private Long supporter;
	
	
	public SupporterAssignmentPK() {
		super();
	}


	public SupporterAssignmentPK(Long habit, Long user) {
		super();
		this.habit = habit;
		this.supporter = user;
	}
	


	public Long getHabit() {
		return habit;
	}


	public void setHabit(Long habit) {
		this.habit = habit;
	}


	public Long getUser() {
		return supporter;
	}


	public void setUser(Long user) {
		this.supporter = user;
	}


	@Override
	public int hashCode() {
		return Objects.hash(habit, supporter);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SupporterAssignmentPK other = (SupporterAssignmentPK) obj;
		return Objects.equals(habit, other.habit) && Objects.equals(supporter, other.supporter);
	}
	
	
}
