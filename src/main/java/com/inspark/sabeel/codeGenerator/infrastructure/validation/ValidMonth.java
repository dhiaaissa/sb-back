package com.inspark.sabeel.codeGenerator.infrastructure.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = MonthValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidMonth {
    String message() default "Invalid month: must be between 1 and 12";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}