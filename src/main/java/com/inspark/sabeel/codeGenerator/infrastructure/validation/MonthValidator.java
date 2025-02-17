package com.inspark.sabeel.codeGenerator.infrastructure.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MonthValidator implements ConstraintValidator<ValidMonth, Integer> {

    @Override
    public void initialize(ValidMonth constraintAnnotation) {
    }

    @Override
    public boolean isValid(Integer month, ConstraintValidatorContext context) {
        return month != null && month >= 1 && month <= 12;
    }
}