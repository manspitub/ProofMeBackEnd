package com.proofme.manspitub.ProofMeProject.exception;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

public class ApiError {

	private HttpStatus status;
	@JsonFormat(shape = Shape.STRING, pattern = "dd/MM/yyyy hh:mm:ss")
	private LocalDateTime date;
	private String message;
	private List<FieldErrorDetails> errors; // lista de campos con error

	public ApiError(HttpStatus status, LocalDateTime date, String message) {
		super();
		this.status = status;
		this.date = date;
		this.message = message;
	}

	public ApiError(HttpStatus status, LocalDateTime date, String message, List<FieldErrorDetails> errors) {
		super();
		this.status = status;
		this.date = date;
		this.message = message;
		this.errors = errors;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<FieldErrorDetails> getErrors() {
		return errors;
	}

	public void setErrors(List<FieldErrorDetails> errors) {
		this.errors = errors;
	}

	public static class FieldErrorDetails {
		private String field;
		private Object rejectedValue;
		private String errorMessage;

		public FieldErrorDetails(String field, Object rejectedValue, String errorMessage) {
			this.field = field;
			this.rejectedValue = rejectedValue;
			this.errorMessage = errorMessage;
		}

		public String getField() {
			return field;
		}

		public void setField(String field) {
			this.field = field;
		}

		public Object getRejectedValue() {
			return rejectedValue;
		}

		public void setRejectedValue(Object rejectedValue) {
			this.rejectedValue = rejectedValue;
		}

		public String getErrorMessage() {
			return errorMessage;
		}

		public void setErrorMessage(String errorMessage) {
			this.errorMessage = errorMessage;
		}

		// getters y setters
	}
}
