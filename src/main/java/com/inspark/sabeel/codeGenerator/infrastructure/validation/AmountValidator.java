package com.inspark.sabeel.codeGenerator.infrastructure.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AmountValidator implements ConstraintValidator<ValidAmount, Integer> {

    @Override
    public void initialize(ValidAmount constraintAnnotation) {
    }

    @Override
    public boolean isValid(Integer amount, ConstraintValidatorContext context) {
        return amount != null && amount >= 1 && amount <= 100;
    }
}