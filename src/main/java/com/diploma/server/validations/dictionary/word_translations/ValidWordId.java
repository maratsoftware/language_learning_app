package com.diploma.server.validations.dictionary.word_translations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = WordIdValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidWordId {
    String message() default "Слова с указанным ID не существует";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}