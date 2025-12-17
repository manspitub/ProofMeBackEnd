package com.proofme.manspitub.ProofMeProject.validation;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EnumValidatorImpl implements ConstraintValidator<EnumValidator, String> {

	private List<String> acceptedValues;

	@Override
	public void initialize(EnumValidator annotation) {
		acceptedValues = Arrays.stream(annotation.enumClass().getEnumConstants()).map(Enum::name)
				.collect(Collectors.toList());
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if (value == null)
			return true; // Deja que @NotNull maneje nulls
		boolean valid = acceptedValues.contains(value);
		if (!valid) {
			// Reemplazar placeholders en el mensaje
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate(
					"Valor inválido para el campo. Valores permitidos: " + acceptedValues).addConstraintViolation();
		}
		return valid;
	}

}
